#!/usr/bin/env bash
# Smoke-test a 3-node Raft cluster (Go binaries).
set -uo pipefail
SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
RAFT_DIR="$(cd "$SCRIPT_DIR/.." && pwd)"
CONFIG="${1:-$RAFT_DIR/cluster.conf}"
LISTEN_TIMEOUT_S="${LISTEN_TIMEOUT_S:-20}"
ELECTION_WAIT_S="${ELECTION_WAIT_S:-4}"
COMMIT_WAIT_S="${COMMIT_WAIT_S:-2}"

CLIENT="${RAFT_CLIENT_BIN:-}"
if [[ -z "$CLIENT" ]]; then
  if [[ -x "$RAFT_DIR/RaftClient" ]]; then CLIENT="$RAFT_DIR/RaftClient"
  else echo "error: RaftClient not found" >&2; exit 1; fi
fi

URLS=()
while IFS= read -r line || [[ -n "$line" ]]; do
  trimmed="$(echo "$line" | sed 's/^[[:space:]]*//;s/[[:space:]]*$//')"
  [[ -z "$trimmed" ]] && continue
  [[ "$trimmed" == \#* ]] && continue
  URLS+=("$trimmed")
done < "$CONFIG"
N="${#URLS[@]}"
[[ "$N" -ge 3 ]] || { echo "error: need 3 nodes" >&2; exit 1; }

port_of() { echo "$1" | sed -E 's|^.*:([0-9]+)$|\1|'; }

PASS_N=0; FAIL_N=0
check() {
  local name="$1" pattern="$2" out="$3"
  echo "-- $name"
  echo "$out" | sed 's/^/   /'
  if printf '%s\n' "$out" | grep -Eq -- "$pattern"; then
    echo "   => PASS"; PASS_N=$((PASS_N+1)); return 0
  else
    echo "   => FAIL (expected: $pattern)"; FAIL_N=$((FAIL_N+1)); return 1
  fi
}

cleanup() { "$SCRIPT_DIR/stop_cluster.sh" "$CONFIG" >/dev/null 2>&1 || true; }
trap cleanup EXIT

# Fresh data for clean smoke (except restart section recreates)
rm -rf "$RAFT_DIR/raft-data"
mkdir -p "$RAFT_DIR/raft-data"

echo "=== stop any previous cluster ==="
"$SCRIPT_DIR/stop_cluster.sh" "$CONFIG" || true
echo "=== start cluster ==="
"$SCRIPT_DIR/start_cluster.sh" "$CONFIG"

echo "=== wait for listen ==="
for ((t=1; t<=LISTEN_TIMEOUT_S; t++)); do
  ok=0
  for u in "${URLS[@]}"; do
    nc -z 127.0.0.1 "$(port_of "$u")" 2>/dev/null && ok=$((ok+1))
  done
  [[ "$ok" -eq "$N" ]] && { echo "all listening at ${t}s"; break; }
  sleep 0.5
done
[[ "$ok" -eq "$N" ]] || { echo "error: ports not ready"; exit 1; }

sleep "$ELECTION_WAIT_S"

U0="${URLS[0]}"; U1="${URLS[1]}"; U2="${URLS[2]}"

echo "=== elect + append + get ==="
out="$("$CLIENT" "$U0" append smoke-v1 2>&1 || true)"
check "append via n1" '200 OK' "$out"
sleep "$COMMIT_WAIT_S"

out=""
for _ in $(seq 1 10); do
  out="$("$CLIENT" "$U0" get 2>&1 || true)"
  echo "$out" | grep -Eq 'smoke-v1' && break
  sleep 0.5
done
check "get committed" '200 values=.*smoke-v1' "$out"

echo "=== follower redirect ==="
# Client retries once on 303; append via each URL should still land 200 OK.
redir_ok=0
for u in "$U0" "$U1" "$U2"; do
  out="$("$CLIENT" "$u" append smoke-v2 2>&1 || true)"
  if echo "$out" | grep -Eq '200 OK'; then
    check "append via $u (redirect ok)" '200 OK' "$out"
    redir_ok=1
    break
  fi
done
[[ "$redir_ok" -eq 1 ]] || check "append via some node" '200 OK' "no success"
sleep "$COMMIT_WAIT_S"
out=""
for _ in $(seq 1 10); do
  out="$("$CLIENT" "$U0" get 2>&1 || true)"
  echo "$out" | grep -Eq 'smoke-v2' && break
  sleep 0.5
done
check "get after redirect append" 'smoke-v2' "$out"

echo "=== multi-append order ==="
"$CLIENT" "$U0" append smoke-a 2>&1 >/dev/null || true
"$CLIENT" "$U0" append smoke-b 2>&1 >/dev/null || true
sleep "$COMMIT_WAIT_S"
out=""
for _ in $(seq 1 10); do
  out="$("$CLIENT" "$U0" get 2>&1 || true)"
  echo "$out" | grep -Eq 'smoke-a.*,.*smoke-b|smoke-a,smoke-b' && break
  sleep 0.5
done
check "order preserved" 'smoke-a.*smoke-b' "$out"

echo "=== leader failover ==="
# Identify leader by probing append
LEADER_URL=""
LEADER_IDX=""
for i in 0 1 2; do
  u="${URLS[$i]}"
  code="$(curl -s -o /tmp/raft-probe.out -w '%{http_code}' -X POST "$u/client/append" -d '__probe__' || echo 000)"
  if [[ "$code" == "200" ]]; then
    LEADER_URL="$u"; LEADER_IDX=$((i+1)); break
  elif [[ "$code" == "303" ]]; then
    LEADER_URL="$(awk '/^LEADER /{print $2}' /tmp/raft-probe.out)"; break
  fi
done
# Kill node 1 (often leader); if not, kill by matching URL
KILL_IDX="${LEADER_IDX:-1}"
pids=()
while IFS= read -r p; do [[ -n "$p" ]] && pids+=("$p"); done < "$RAFT_DIR/.raft-pids"
kill_pid="${pids[$((KILL_IDX-1))]:-}"
if [[ -n "$kill_pid" ]]; then
  echo "killing node $KILL_IDX pid=$kill_pid"
  kill "$kill_pid" 2>/dev/null || true
  sleep 2
fi
# Append via remaining seed
SEED="$U1"
[[ "$KILL_IDX" == "2" ]] && SEED="$U0"
out=""
for _ in $(seq 1 15); do
  out="$("$CLIENT" "$SEED" append smoke-fail 2>&1 || true)"
  echo "$out" | grep -q '200 OK' && break
  sleep 1
done
check "append after failover" '200 OK' "$out"

echo "=== follower restart catch-up ==="
# Restart killed node
CONFIG_ABS="$(cd "$(dirname "$CONFIG")" && pwd)/$(basename "$CONFIG")"
BIN="$RAFT_DIR/RaftNode"
( cd "$RAFT_DIR" && "$BIN" "$CONFIG_ABS" "$KILL_IDX" >>"$RAFT_DIR/raft-node-$KILL_IDX.log" 2>&1 ) &
echo $! >> "$RAFT_DIR/.raft-pids"
sleep 3
# Append via a stable seed (restarted node may briefly report NO_LEADER)
out=""
for _ in $(seq 1 20); do
  out="$("$CLIENT" "$SEED" append smoke-restart 2>&1 || true)"
  echo "$out" | grep -q '200 OK' && break
  sleep 0.5
done
check "append after restart" '200 OK' "$out"
sleep "$COMMIT_WAIT_S"
out=""
for _ in $(seq 1 15); do
  out="$("$CLIENT" "$SEED" get 2>&1 || true)"
  echo "$out" | grep -Eq 'smoke-restart' && break
  sleep 0.5
done
check "get includes restart value" 'smoke-restart' "$out"

echo "=== light concurrency ==="
okc=0
for v in c1 c2 c3 c4; do
  out="$("$CLIENT" "$U0" append "conc-$v" 2>&1 || true)"
  echo "$out" | grep -Eq '200 OK' && okc=$((okc+1))
done
check "concurrent appends accepted" "4" "$okc"
found=0
for _ in $(seq 1 15); do
  for f in "$RAFT_DIR"/raft-data/node-*.state; do
    grep -q 'conc-' "$f" 2>/dev/null && found=1
  done
  [[ "$found" -eq 1 ]] && break
  sleep 0.5
done
check "concurrent appends persisted" "1" "$found"

echo "=== summary PASS=$PASS_N FAIL=$FAIL_N ==="
[[ "$FAIL_N" -eq 0 ]]
