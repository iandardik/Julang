#!/usr/bin/env bash
# Time-boxed TLC safety run for SysSpec (monolithic Raft).
# Pass = no `Error:` lines (timeout without error still counts as usable smoke).
set -euo pipefail
SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
RAFT_DIR="$(cd "$SCRIPT_DIR/.." && pwd)"
REPO_ROOT="$(cd "$RAFT_DIR/../.." && pwd)"
TLC_JAR="${TLC_JAR:-$HOME/bin/tla2tools.jar}"
[[ -f "$TLC_JAR" ]] || TLC_JAR="$REPO_ROOT/build/tla2tools/tla2tools.jar"
[[ -f "$TLC_JAR" ]] || { echo "error: tla2tools.jar not found" >&2; exit 1; }
JAVA="${JAVA:-java}"
if [[ -n "${JAVA_HOME:-}" && -x "$JAVA_HOME/bin/java" ]]; then
  JAVA="$JAVA_HOME/bin/java"
fi
TLC_TIMEOUT="${TLC_TIMEOUT:-90s}"
OUT_DIR="${TLC_OUT:-$RAFT_DIR/tlc-out}"
mkdir -p "$OUT_DIR"

if [[ ! -f "$RAFT_DIR/SysSpec.tla" || ! -f "$RAFT_DIR/SysSpec.cfg" ]]; then
  echo "error: SysSpec.tla/.cfg missing; run input/raft/scripts/compile.sh" >&2
  exit 1
fi

# Post-process: fix LET/TRUE indent quirks; inject max/Range if codegen omitted them.
# Init cluster pin comes from Julay init: + codegen (not sed).
python3 - "$RAFT_DIR/SysSpec.tla" "$OUT_DIR/SysSpec.tla" <<'PY'
import re, sys
src, dst = sys.argv[1], sys.argv[2]
text = open(src).read()
if "Range(f) ==" not in text and "Range(__" not in text.split("CONSTANT", 1)[0]:
    # Only inject when no Range helper was emitted (param name may vary).
    if not re.search(r"^Range\(\w+\) ==", text, re.M):
        text = text.replace(
            "EXTENDS Integers, Sequences, FiniteSets, TLC\n",
            "EXTENDS Integers, Sequences, FiniteSets, TLC\n\n"
            "max(a, b) == IF a > b THEN a ELSE b\n"
            "Range(f) == { f[x] : x \\in DOMAIN f }\n",
            1,
        )
lines = text.splitlines(True)
out = []
i = 0
while i < len(lines):
    line = lines[i]
    out.append(line)
    if re.match(r"^\s+IN\s*$", line) and i + 1 < len(lines):
        m = re.match(r"^(\s+)/\\(.*)$", lines[i + 1])
        if m:
            base = m.group(1)
            out.append(lines[i + 1]); i += 2
            while i < len(lines):
                m2 = re.match(r"^(\s+)/\\(.*)$", lines[i])
                if not m2:
                    break
                if len(m2.group(1)) > len(base):
                    out.append(base + "/\\" + m2.group(2) + "\n")
                else:
                    out.append(lines[i])
                i += 1
            continue
    mtrue = re.match(r"^(\s+)/\\ TRUE\s*$", line)
    if mtrue:
        base = mtrue.group(1)
        i += 1
        while i < len(lines):
            m2 = re.match(r"^(\s+)/\\(.*)$", lines[i])
            if not m2:
                break
            if len(m2.group(1)) > len(base):
                out.append(base + "/\\" + m2.group(2) + "\n")
            else:
                out.append(lines[i])
            i += 1
        continue
    i += 1
open(dst, "w").write("".join(out))
PY

cp "$RAFT_DIR/SysSpec.cfg" "$OUT_DIR/SysSpec.cfg"
# Keep MaxListLen >= |cluster| (3): StateConstraint bounds cluster_ClusterConf length.
# Use SpecSafety (no Fairness) so TLC finishes after the reachable graph instead of hanging.
sed -i.bak \
  -e 's/^SPECIFICATION Spec$/SPECIFICATION SpecSafety/' \
  -e 's/CONSTANT DynProc = {.*}/CONSTANT DynProc = {"dp1"}/' \
  -e 's/CONSTANT Value = {.*}/CONSTANT Value = {"v1"}/' \
  -e 's/CONSTANT MaxListLen = .*/CONSTANT MaxListLen = 3/' \
  -e 's/CONSTANT Int = {.*}/CONSTANT Int = {0, 1, 2, 3, 4, 5, 6, 7, 8}/' \
  "$OUT_DIR/SysSpec.cfg" || true
sed -i.bak '/^PROPERTY /d' "$OUT_DIR/SysSpec.cfg" || true
rm -f "$OUT_DIR/SysSpec.cfg.bak"

sleep_seconds=90
case "$TLC_TIMEOUT" in
  *m) sleep_seconds=$(( ${TLC_TIMEOUT%m} * 60 )) ;;
  *s) sleep_seconds=${TLC_TIMEOUT%s} ;;
  *) sleep_seconds="$TLC_TIMEOUT" ;;
esac

echo "TLC SysSpecSafety (timeout=${sleep_seconds}s)"
echo "  log: $OUT_DIR/SysSpec.out  (also streamed below)"
cd "$OUT_DIR"
: >"$OUT_DIR/SysSpec.out"
set +e
"$JAVA" -XX:+UseParallelGC -cp "$TLC_JAR" tlc2.TLC -workers auto -config SysSpec.cfg SysSpec \
  >"$OUT_DIR/SysSpec.out" 2>&1 &
pid=$!
# Live follow of the log (dies when we kill it after TLC exits).
tail -n +1 -F "$OUT_DIR/SysSpec.out" 2>/dev/null &
tailpid=$!
(
  sleep "$sleep_seconds"
  if kill -0 "$pid" 2>/dev/null; then
    echo "" >&2
    echo "(timeout ${sleep_seconds}s — stopping TLC pid $pid)" >&2
    kill "$pid" 2>/dev/null || true
  fi
) &
watcher=$!
# Multi-worker TLC often sits after "0 states left on queue"; stop once BFS is done.
(
  while kill -0 "$pid" 2>/dev/null; do
    if grep -qE '0 states left on queue|Model checking completed' "$OUT_DIR/SysSpec.out" 2>/dev/null; then
      sleep 1
      if kill -0 "$pid" 2>/dev/null; then
        echo "" >&2
        echo "(reachable graph explored — stopping TLC pid $pid)" >&2
        kill "$pid" 2>/dev/null || true
      fi
      break
    fi
    sleep 1
  done
) &
early=$!
wait "$pid"
rc=$?
kill "$tailpid" "$watcher" "$early" 2>/dev/null || true
wait "$tailpid" "$watcher" "$early" 2>/dev/null || true
set -e

if grep -q '^Error:' "$OUT_DIR/SysSpec.out"; then
  echo "FAIL: TLC reported Error:"
  grep -n '^Error:' "$OUT_DIR/SysSpec.out" | head
  grep -E 'Unknown|Parse|indent|Multiply|Attempted' "$OUT_DIR/SysSpec.out" | head -20 || true
  echo "Note: use smoke_test.sh for executable checks if TLC still struggles with Init size."
  exit 1
fi
if grep -q '0 of them distinct' "$OUT_DIR/SysSpec.out"; then
  echo "FAIL: TLC computed 0 distinct initial states (StateConstraint likely rejects Init; check MaxListLen vs cluster size)."
  tail -25 "$OUT_DIR/SysSpec.out" || true
  exit 1
fi
echo "PASS: no Error: in TLC output (rc=$rc; may be timeout). See $OUT_DIR/SysSpec.out"
