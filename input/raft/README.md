# Raft (Julang Go example)

Three-node Raft: election, log replication, client append/get with leader redirect, and simple durable `currentTerm` / `votedFor` / `log` via `writeFile`. Append waits for **quorum commit** before returning OK. No membership changes or snapshots.

## Layout

| Path | Role |
|------|------|
| `node/` | `RaftNode` — state hub, election, replication, HTTP RPC |
| `client/` | `RaftClient` — CLI with one `303 LEADER` retry |
| `specs/` | `PerfectNet` + monolithic `SysSpec` (Election Safety + State Machine Safety) |
| `sys.jul` | `compile RaftNode, RaftClient, SysSpec` |
| `scripts/` | compile, start/stop, smoke, TLC, tier-0 bench |

Style matches [`input/sharded_kv/`](../sharded_kv/): small procs, `serveHttp`, delay-backed timeout children, PerfectNet bags, client alphabet as `unsynced`.

The executable and `SysSpec` share the same timer helpers. TLC abstracts away the wall-clock delay and gives each helper two lifetime slots per node via `DynProc`. Every arm uses one slot, even if a reset or nudge invalidates it. Once both slots are used, TLC cannot explore further arms of that helper at that node. The executable can continue creating children.

## Quick start

```bash
# from repo root (needs ./gradlew shadowJar once)
input/raft/scripts/compile.sh
input/raft/scripts/smoke_test.sh
```

Cluster ports are `5001–5003` (`cluster.conf`). Durable files live under `raft-data/`.

## Model checking

```bash
input/raft/scripts/compile.sh
# hand-run (preferred): Init is a singleton (Julay init: pins); use SpecSafety cfg
java -XX:+UseParallelGC -cp "$HOME/bin/tla2tools.jar" tlc2.TLC \
  -workers auto -config input/raft/SysSpec.cfg input/raft/SysSpec
# or time-boxed wrapper:
TLC_TIMEOUT=90s input/raft/scripts/tlc_sys.sh
```

`compile.sh` writes `SPECIFICATION SpecSafety` and modest `Int`/`DynProc` constants. Init pins `ClusterConf.cluster` / `RaftState.cluster` from Julay `init:` (no hand-edited TLA). Pass = no `Error:` in the TLC log.

## Benchmarks

```bash
BENCH_OPS=100 BENCH_CLIENTS=1 input/raft/scripts/bench_tier0.sh
# optional PGo compare (needs tools/pgo built):
input/raft/scripts/compare_sanity.sh
```

See [`scripts/BASELINE.md`](scripts/BASELINE.md) for measured numbers on this host.
