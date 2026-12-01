# Raft Tier-0 baseline (sanity check)

Localhost microbench on one machine. **Not** a paper figure — wire format and durability still differ. As of 2026-11-23, Julay **waits for quorum commit** before ACKing append (aligned with PGo put completion more closely than the earlier leader-log-only ACK).

## Numbers (2026-11-23, same host, post commit-wait)

| System | Workload | Clients | Ops | Throughput (ok RPS) | p50 latency | Notes |
|--------|----------|---------|-----|---------------------|-------------|--------|
| **Julay Raft (Go)** | append (wait commit) | 1 | 100 | **~40** | **~26 ms** | HTTP; ACK after `commitIndex` covers entry; `writeFile` durable log |
| **PGo raftkvs** | put | 1 | 100 | **~49** | *(wall only)* | TCP + Badger; wall includes client start |
| **Julang Raft (old JAR)** | append | 1 | 20 | **~0.7** | — | Kotlin + SMT (historical) |
| Julay Raft (leader-ACK only, prior) | append | 1 | 100 | ~1300–1390 | ~0.5 ms | *superseded* — did not wait for quorum |

Rough ratios (1-client sequential):

- Julay Go (commit-wait) vs PGo: **~0.8×** (same ballpark; PGo slightly ahead on this run)
- Julay Go vs old JAR: **still ≫** (~50×+)

## How to reproduce

```bash
input/raft/scripts/compile.sh
BENCH_OPS=100 BENCH_CLIENTS=1 input/raft/scripts/bench_tier0.sh
BENCH_OPS=100 input/raft/scripts/bench_pgo_raftkvs.sh   # needs tools/pgo built
input/raft/scripts/compare_sanity.sh
```

## Why this is only a sanity check

- **Julay Raft**: HTTP text protocol; full-file `writeFile` persist; no Badger; no snapshots/membership.
- **PGo raftkvs**: TCP mailboxes + Raft quorum + Badger; different API (`put` vs log `append`).
- Localhost only; no WAN / YCSB.

Sanity claim: with commit-before-ACK, **Julay Raft and PGo raftkvs are in the same RPS band** on this host; both remain far above the old Kotlin Raft example.
