#!/usr/bin/env bash
set -euo pipefail
SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
RAFT_DIR="$(cd "$SCRIPT_DIR/.." && pwd)"
REPO_ROOT="$(cd "$RAFT_DIR/../.." && pwd)"
JAR="${JULAYC_JAR:-$REPO_ROOT/build/libs/julayc.jar}"
if [[ ! -f "$JAR" ]]; then
  echo "error: julayc not found at $JAR (run ./gradlew shadowJar)" >&2
  exit 1
fi
JAVA="${JAVA:-java}"
if [[ -n "${JAVA_HOME:-}" && -x "$JAVA_HOME/bin/java" ]]; then
  JAVA="$JAVA_HOME/bin/java"
fi
cd "$REPO_ROOT"
echo "Compiling input/raft/sys.jul"
"$JAVA" -jar "$JAR" ${JULAYC_OPTS:-} input/raft/sys.jul
mv -f "$REPO_ROOT/RaftNode" "$RAFT_DIR/RaftNode"
mv -f "$REPO_ROOT/RaftClient" "$RAFT_DIR/RaftClient"
for name in SysSpec; do
  [[ -f "$REPO_ROOT/${name}.tla" ]] && mv -f "$REPO_ROOT/${name}.tla" "$RAFT_DIR/${name}.tla"
  [[ -f "$REPO_ROOT/${name}.cfg" ]] && mv -f "$REPO_ROOT/${name}.cfg" "$RAFT_DIR/${name}.cfg"
done
# Hand-run TLC: SpecSafety (no Fairness); modest Int/DynProc so unsynced offer* arms stay small.
# Spec / full constants remain expressible in the .tla; Init cluster pins come from Julay.
if [[ -f "$RAFT_DIR/SysSpec.cfg" ]]; then
  sed -i.bak \
    -e 's/^SPECIFICATION Spec$/SPECIFICATION SpecSafety/' \
    -e 's/CONSTANT DynProc = {.*}/CONSTANT DynProc = {"dp1"}/' \
    -e 's/CONSTANT Value = {.*}/CONSTANT Value = {"v1"}/' \
    -e 's/CONSTANT MaxListLen = .*/CONSTANT MaxListLen = 3/' \
    -e 's/CONSTANT Int = {.*}/CONSTANT Int = {0, 1, 2, 3, 4}/' \
    "$RAFT_DIR/SysSpec.cfg" || true
  sed -i.bak '/^PROPERTY /d' "$RAFT_DIR/SysSpec.cfg" || true
  rm -f "$RAFT_DIR/SysSpec.cfg.bak"
fi
rm -rf "$REPO_ROOT/RaftNode-jul-build" "$REPO_ROOT/RaftClient-jul-build"
chmod +x "$RAFT_DIR/RaftNode" "$RAFT_DIR/RaftClient"
echo "Wrote $RAFT_DIR/RaftNode $RAFT_DIR/RaftClient $RAFT_DIR/SysSpec.tla"
