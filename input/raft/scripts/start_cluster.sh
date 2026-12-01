#!/usr/bin/env bash
set -euo pipefail
SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
RAFT_DIR="$(cd "$SCRIPT_DIR/.." && pwd)"
REPO_ROOT="$(cd "$RAFT_DIR/../.." && pwd)"
CONFIG="${1:-$RAFT_DIR/cluster.conf}"
PIDFILE="$(dirname "$CONFIG")/.raft-pids"
LOGDIR="$(dirname "$CONFIG")"
DATADIR="$(dirname "$CONFIG")/raft-data"

if [[ -n "${RAFT_NODE_BIN:-}" ]]; then
  BIN="$RAFT_NODE_BIN"
elif [[ -x "$RAFT_DIR/RaftNode" ]]; then
  BIN="$RAFT_DIR/RaftNode"
elif [[ -x "$REPO_ROOT/RaftNode" ]]; then
  BIN="$REPO_ROOT/RaftNode"
else
  echo "error: RaftNode not found; run input/raft/scripts/compile.sh" >&2
  exit 1
fi

URLS=()
while IFS= read -r line || [[ -n "$line" ]]; do
  trimmed="$(echo "$line" | sed 's/^[[:space:]]*//;s/[[:space:]]*$//')"
  [[ -z "$trimmed" ]] && continue
  [[ "$trimmed" == \#* ]] && continue
  URLS+=("$trimmed")
done < "$CONFIG"
N="${#URLS[@]}"
[[ "$N" -gt 0 ]] || { echo "error: no URLs in $CONFIG" >&2; exit 1; }

CONFIG_ABS="$(cd "$(dirname "$CONFIG")" && pwd)/$(basename "$CONFIG")"
mkdir -p "$DATADIR"
: > "$PIDFILE"
echo "Starting $N RaftNode(s) from $CONFIG_ABS"

i=1
while [[ "$i" -le "$N" ]]; do
  state="$DATADIR/node-$i.state"
  if [[ ! -f "$state" ]]; then
    printf 'term=0\nvotedFor=0\nlog=\n' > "$state"
  fi
  log="$LOGDIR/raft-node-$i.log"
  # Run with cwd=LOGDIR so raft-data/ relative persist paths resolve
  ( cd "$LOGDIR" && "$BIN" "$CONFIG_ABS" "$i" >"$log" 2>&1 ) &
  pid=$!
  echo "$pid" >> "$PIDFILE"
  echo "  node $i (${URLS[$((i - 1))]}) pid=$pid log=$log"
  i=$((i + 1))
done
echo "PIDs written to $PIDFILE"
