#!/usr/bin/env bash
# Delegate to the shared SKV PGo raftkvs bench (same binary / config).
set -euo pipefail
SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
REPO_ROOT="$(cd "$SCRIPT_DIR/../../.." && pwd)"
exec "$REPO_ROOT/input/sharded_kv/scripts/bench_pgo_raftkvs.sh" "$@"
