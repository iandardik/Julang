#!/usr/bin/env bash
# Sanity compare: Julang Raft (Go) append vs PGo raftkvs put (tier-0 localhost).
set -euo pipefail
SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
RAFT_DIR="$(cd "$SCRIPT_DIR/.." && pwd)"
REPO_ROOT="$(cd "$RAFT_DIR/../.." && pwd)"

BENCH_OPS="${BENCH_OPS:-100}"
BENCH_CLIENTS="${BENCH_CLIENTS:-1}"
SKIP_PGO="${SKIP_PGO:-0}"

OUT_DIR="${COMPARE_OUT_DIR:-$RAFT_DIR/bench-out}"
mkdir -p "$OUT_DIR"
STAMP="$(date +%Y%m%d-%H%M%S)"
SUMMARY="$OUT_DIR/compare-$STAMP.txt"

{
  echo "=== Julang Raft vs PGo raftkvs ($STAMP) ==="
  echo "host=$(hostname)"
  echo
} | tee "$SUMMARY"

echo ">>> Julang Raft (append, ops=$BENCH_OPS clients=$BENCH_CLIENTS)"
RAFT_LOG="$OUT_DIR/raft-$STAMP.log"
BENCH_OPS="$BENCH_OPS" BENCH_CLIENTS="$BENCH_CLIENTS" BENCH_MODE=append \
  "$SCRIPT_DIR/bench_tier0.sh" 2>&1 | tee "$RAFT_LOG"
{
  echo "--- Julang Raft ---"
  grep -E 'throughput_ok_rps=|latency_ms:|ops_total=' "$RAFT_LOG" | head -20
  echo
} | tee -a "$SUMMARY"

if [[ "$SKIP_PGO" != "1" ]]; then
  echo ">>> PGo raftkvs (put, ops=$BENCH_OPS)"
  PGO_LOG="$OUT_DIR/pgo-$STAMP.log"
  if BENCH_OPS="$BENCH_OPS" "$SCRIPT_DIR/bench_pgo_raftkvs.sh" 2>&1 | tee "$PGO_LOG"; then
    {
      echo "--- PGo raftkvs ---"
      grep -E 'throughput|ops|rps|RPS|latency' "$PGO_LOG" | head -30 || true
      echo
    } | tee -a "$SUMMARY"
  else
    echo "warn: PGo bench skipped/failed (build tools/pgo or set SKIP_PGO=1)" | tee -a "$SUMMARY"
  fi
fi

echo "Summary written to $SUMMARY"
