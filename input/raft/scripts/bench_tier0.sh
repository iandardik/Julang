#!/usr/bin/env bash
# Tier-0 Raft benchmark: start localhost cluster → append load → report → stop.
#
# Usage: ./bench_tier0.sh [configPath]
#
# Env (optional):
#   BENCH_OPS           ops per client (default 100)
#   BENCH_CLIENTS       concurrent clients (default 1)
#   BENCH_MODE          append | get | mix | appendget (default append)
#   BENCH_TIMEOUT_S     per-request HTTP timeout (default 10)
#   LISTEN_TIMEOUT_S    max seconds to wait for ports (default 20)
#   ELECTION_WAIT_S     wait after listen for election (default 3)
#   KEEP_CLUSTER=1      leave the cluster running after the bench

set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
RAFT_DIR="$(cd "$SCRIPT_DIR/.." && pwd)"
CONFIG="${1:-$RAFT_DIR/cluster.conf}"

BENCH_OPS="${BENCH_OPS:-100}"
BENCH_CLIENTS="${BENCH_CLIENTS:-1}"
BENCH_MODE="${BENCH_MODE:-append}"
BENCH_TIMEOUT_S="${BENCH_TIMEOUT_S:-10}"
LISTEN_TIMEOUT_S="${LISTEN_TIMEOUT_S:-20}"
ELECTION_WAIT_S="${ELECTION_WAIT_S:-3}"
KEEP_CLUSTER="${KEEP_CLUSTER:-0}"

if [[ ! -f "$CONFIG" ]]; then
  echo "error: config not found: $CONFIG" >&2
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
[[ "$N" -gt 0 ]] || { echo "error: no node URLs in $CONFIG" >&2; exit 1; }

port_from_url() { echo "$1" | sed -E 's|^.*:([0-9]+)$|\1|'; }

PORTS=()
for url in "${URLS[@]}"; do
  PORTS+=("$(port_from_url "$url")")
done

cleanup() {
  if [[ "$KEEP_CLUSTER" != "1" ]]; then
    "$SCRIPT_DIR/stop_cluster.sh" "$CONFIG" >/dev/null 2>&1 || true
  fi
}
trap cleanup EXIT

echo "=== Tier 0 Raft bench ==="
echo "config=$CONFIG ops=$BENCH_OPS clients=$BENCH_CLIENTS mode=$BENCH_MODE"

echo "=== stop any previous cluster ==="
"$SCRIPT_DIR/stop_cluster.sh" "$CONFIG" || true

rm -rf "$RAFT_DIR/raft-data"
mkdir -p "$RAFT_DIR/raft-data"

echo "=== start cluster ==="
"$SCRIPT_DIR/start_cluster.sh" "$CONFIG"

echo "=== wait for listen (≤${LISTEN_TIMEOUT_S}s) ==="
ready=0
for ((i = 1; i <= LISTEN_TIMEOUT_S; i++)); do
  ok=0
  for port in "${PORTS[@]}"; do
    if nc -z 127.0.0.1 "$port" 2>/dev/null; then
      ok=$((ok + 1))
    fi
  done
  if [[ "$ok" -eq "$N" ]]; then
    echo "all $N ports listening at ${i}s"
    ready=1
    break
  fi
  sleep 1
done
[[ "$ready" -eq 1 ]] || { echo "error: only $ok/$N ports listening" >&2; exit 1; }

sleep "$ELECTION_WAIT_S"

SEED_URL="${URLS[0]}"
echo "=== load via $SEED_URL ==="
python3 "$SCRIPT_DIR/bench_load.py" \
  --url "$SEED_URL" \
  --ops "$BENCH_OPS" \
  --clients "$BENCH_CLIENTS" \
  --mode "$BENCH_MODE" \
  --timeout "$BENCH_TIMEOUT_S" \
  --value-prefix "tier0-$(date +%s)"

echo "=== Tier 0 Raft bench finished ==="
