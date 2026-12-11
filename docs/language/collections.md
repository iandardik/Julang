# Collections

Built-in `List`, `Map`, and `Set` values. Collection values are updated by reassignment (and, for lists and maps, by transit index updates). On action sync, arguments are passed **by copy**, never by reference.

Julay does **not** have first-class function values: lambdas exist only as arguments to higher-order collection calls, and bodies are inlined at compile time.

Collection constructors, `splice`, and `allDistinct` are funlib: import each name you use (`julay.funlib.listOf`, `setOf`, `mapOf`, `splice`, `allDistinct`).

## Quick comparison

| | `List<T>` | `Map<K, V>` | `Set<T>` |
|--|-----------|-------------|----------|
| Constructor | `listOf(…)`, typed `listOf()` / `listOf<T>()` | `mapOf(k to v, …)`, typed `mapOf()` / `mapOf<K, V>()` | `setOf(…)`, typed `setOf()` / `setOf<T>()` |
| `+` | concat | — | union |
| `-` | — | — | difference |
| `in` | element | **key** | element |
| Index read | `xs[i]` (`Int`) | `m[k]` | — |
| Slice | `splice(xs, start, end)` | — | — |
| Index assign (transit) | `xs[i] := v` | `m[k] := v` | — |
| `.length` | yes | yes | yes |
| `.keys` | — | → `Set<K>` | — |
| `.filter` / `.map` / `.fold` | yes | — (use `.keys`) | yes |
| `.toSet()` / `.toList()` | `.toSet()` → `Set<T>` | — | `.toList()` → `List<T>` |

## `List<T>`

### Literals

```jul
import julay.funlib.listOf

xs := listOf(1, 2, 3)
ys : List<Int> := listOf()   // empty needs a known List target type
```

Elements must share one type. Untyped empty `listOf()` is a compile error.

### Operators and membership

- `xs + ys` — concatenation (same `List<T>`)
- `=` / `~=` — structural equality
- `e in xs` — element membership
- `e ~in xs` — not an element (`~(e in xs)`)

```jul
xs := listOf(1, 2)
xs := xs + listOf(3)   // listOf(1, 2, 3)
ok := 2 in xs
missing := 9 ~in xs
```

### Indexing

Lists are **1-based**: valid indices are `1 .. xs.length`. `xs[i]` requires an `Int` index and yields the element type. Out-of-bounds reads (including `0`) throw at runtime (`IndexOutOfBoundsException`). There is no compile-time bounds check.

```jul
n := xs[1]
```

### Splicing

`splice(xs, start, end)` (import `julay.funlib.splice`) yields a `List<T>`. Both bounds must be `Int`. Semantics match TLA+ `SubSeq`: **1-based inclusive** (elements from `start` through `end`, inclusive).

#### Clamp and empty rules

Evaluation order:

1. **Reject illegal bounds** (runtime): `start` must be `>= 1`, and `end` must be `>= 0`. Otherwise throw.
2. **Empty prefix:** if `end < 1` (i.e. `end = 0`), the result is empty. This is useful when a “last included index” can be `0` (nothing selected).
3. **Clamp only `end`:** let `hi = min(end, xs.length)`. Oversized `end` does **not** throw; it is capped at the last element.
4. **Do not clamp `start` down:** let `lo = start`. If `start` is past the end of the list (`lo > hi`), the result is empty — not a singleton of the last element.
5. **Inclusive slice:** if `lo > hi` (reversed bounds, or `start` past `hi`), return empty; otherwise return elements at indexes `lo .. hi` inclusive.

| Call on `listOf(10, 20, 30, 40)` | Result | Why |
|---------------------------------|--------|-----|
| `splice(xs, 1, 3)` | `10, 20, 30` | Inclusive mid-range |
| `splice(xs, 2, 2)` | `20` | Singleton |
| `splice(xs, 1, 4)` | whole list | Full span |
| `splice(xs, 2, 99)` | `20, 30, 40` | `end` clamped to `4` |
| `splice(xs, 5, 99)` | empty | `start > length` → `lo > hi` |
| `splice(xs, 3, 1)` | empty | Reversed (`lo > hi`) |
| `splice(xs, 1, 0)` | empty | `end = 0` empty prefix |
| `splice(xs, 0, 2)` | **throws** | `start` must be `>= 1` |

```jul
import julay.funlib.splice

xs := listOf(10, 20, 30, 40)
mid := splice(xs, 1, 3)       // listOf(10, 20, 30)
single := splice(xs, 2, 2)    // listOf(20)
clamped := splice(xs, 2, 99)  // listOf(20, 30, 40)
pastEnd := splice(xs, 5, 99)  // listOf()
emptyPrefix := splice(xs, 1, 0) // listOf()
nested := splice(xs, 1, 3)[1] // 10
```

### Updates

Whole-list reassignment:

```jul
xs := listOf(1, 2)
xs := xs + listOf(3)
```

Index assignment in `transit` only:

```jul
xs[1] := 99
```

- Index must be `Int`; value must match `T`.
- Updates an existing slot; does **not** grow the list.
- Out-of-bounds throws at runtime (same as reads).
- Multiple `xs[i] := …` in one action apply in order.
- You cannot mix whole-list `xs := …` and `xs[i] := …` in the same action.

### Size

`xs.length` (intrinsic) or `length(xs)` from `julay.funlib.length`.

### Conversion and uniqueness

`xs.toSet()` is an **intrinsic** method (no import): `List<T>` → `Set<T>`, duplicates dropped.

`allDistinct(xs)` (import `julay.funlib.allDistinct`) is `true` iff every element is unique, including the empty list. It short-circuits on the first duplicate and does not allocate a `Set`. Prefer it over `xs.length = xs.toSet().length`.

```jul
import julay.funlib.allDistinct
import julay.funlib.listOf

xs := listOf(1, 2, 2)
s := xs.toSet()              // setOf(1, 2)
ok := allDistinct(listOf(1, 2, 3))
```

## `Map<K, V>`

### Construction

```jul
import julay.funlib.mapOf
import julay.typelib.pair.Pair

mp := mapOf("a" to 1, "b" to 2)
empty : Map<String, Int> := mapOf()
entry : Pair<String, Int> := "c" to 3
single := mapOf(entry)
```

`mapOf` takes zero or more pairs with matching key and value types. A [pair](types-and-expressions.md#pairs) can be stored in a variable or returned by a function. The `Pair` import is only required when you name the type, as in the declaration of `entry` above.
If more than one pair has the same key, the last pair supplies the value. For example, `mapOf("a" to 1, "a" to 2)["a"]` returns `2`.

### Operators and membership

- `=` / `~=` only (no `+` / `-` on maps)
- `k in mp` tests **key** membership, not value membership
- `k ~in mp` — key absent

```jul
hasA := "a" in mp
missing := "z" ~in mp
```

### Indexing

`mp[k]` requires a key of type `K` and yields `V`. A missing key is a **runtime failure** on both backends: Go panics (`Key … is missing in the map`); TLA+/TLC reports a domain error on bare `mp[k]`. Prefer `if (k in mp) { … }` (including totalizing a reply binding) when the key may be absent. A **residual** guard `k in mp` where `k` is a forward/sync argument from another proc is illegal (receiver filter); see [Composition and actions](composition-and-actions.md#sender--receiver-deduction). Map writes `mp[k] := v` insert or overwrite and do not need prior membership.

### Updates

Whole-map reassignment:

```jul
mp := mapOf("a" to 1)
```

Put in `transit` (insert or overwrite):

```jul
mp["c"] := 3
```

Remove a key (returns a new map; missing key is a no-op):

```jul
mp := mp.remove("a")
```

- Multiple puts to the same map in one action compose in order.
- You cannot mix whole-map `mp := …` and `mp[k] := …` in the same action.

### Keys and size

- `mp.keys` → `Set<K>` (intrinsic)
- `mp.length` / `length(mp)` — entry count

Maps are **not** receivers for `.filter` / `.map` / `.fold`. Iterate keys instead:

```jul
agree := mp.keys.filter(k -> mp[k] >= commitIndex)
```

## `Set<T>`

### Literals

```jul
import julay.funlib.setOf

s := setOf(1, 2)
empty : Set<Int> := setOf()
```

### Operators and membership

- `s + t` — union
- `s - t` — difference
- `=` / `~=`
- `e in s` — element membership
- `e ~in s` — not an element

```jul
s := setOf(1, 2)
s := s + setOf(3)   // setOf(1, 2, 3)
s := s - setOf(1)   // setOf(2, 3)
absent := 9 ~in s
```

No indexing, splicing, or index assignment. Update only by whole reassignment.

### Size and methods

`s.length` / `length(s)`. Sets support `.filter` / `.map` / `.fold` (see below). **Set `.fold` iteration order is unspecified** — prefer `List` when order matters.

`s.toList()` is an **intrinsic** method (no import): `Set<T>` → `List<T>`. **Order is unspecified** (same as set `.fold`). Use it for length, membership, or round-trip `s.toList().toSet() = s`; do not index the result if you need a portable order.

## Empty constructors and typing

Empty `listOf()` / `setOf()` / `mapOf()` need a known collection type. That can come from:

- an assignment, init, or `let` target (`xs : List<Int>` then `xs := listOf()`)
- the same target pushed into `if` / `when` branches and `let` bodies (`s := if (c) setOf() else s`)
- an explicit type argument: `setOf<Int>()`, `listOf<Int>()`, `mapOf<String, Int>()`

| Form | Needs |
|------|--------|
| `listOf()` | known `List<…>` target, or `listOf<T>()` |
| `mapOf()` | known `Map<…>` target, or `mapOf<K, V>()` |
| `setOf()` | known `Set<…>` target, or `setOf<T>()` |

```jul
var xs : List<Int>
xs := listOf()                    // OK
xs := if (reset) listOf() else xs // OK (target pushed into branches)
n := length(listOf())             // error: no target
n := length(setOf<Int>())         // OK
var mp : Map<String, Int>
mp := mapOf()                     // OK
```

Assigning a map constructor result to a list variable (or the reverse) is a type error.

## Properties

| Property | Types | Result |
|----------|-------|--------|
| `.length` | `List`, `Set`, `Map` | `Int` (same as funlib `length`) |
| `.keys` | `Map<K,V>` | `Set<K>` |

```jul
xs.length
mp.keys
mp.keys.length
```

These are **intrinsic** (no `import`). Freestanding `import julay.funlib.length` still works.

## Methods and lambdas

### Lambdas

Unary (for `map` / `filter`):

```jul
i -> i >= 0
```

Binary (for `fold`):

```jul
(acc, x) -> acc + x
```

Lambdas may close over outer variables (state, locals, action args in transit). They are not valid as standalone expressions.

### Methods

| Method | Receiver | Arguments | Result |
|--------|----------|-----------|--------|
| `.filter(p)` | `List` / `Set` | unary pred → `Boolean` | same collection kind |
| `.map(f)` | `List` / `Set` | unary → `U` | `List<U>` / `Set<U>` |
| `.associateWith(f)` | `Set` | unary → `U` | `Map<T, U>` (keys are the set elements) |
| `.fold(init, f)` | `List` / `Set` | init + `(Acc, Elem) -> Acc` | type of `init` |
| `.toSet()` | `List` | none | `Set<T>` (duplicates dropped) |
| `.toList()` | `Set` | none | `List<T>` (order unspecified) |
| `.remove(k)` | `Map` | key of type `K` | same `Map<K,V>` (key absent → unchanged) |

```jul
ys := xs.filter(i -> i >= 3)
ts := s.map(x -> x + 1)
mp := s.associateWith(n -> 1)
n := xs.fold(0, (acc, x) -> acc + x)
agree := mp.keys.filter(k -> mp[k] >= commitIndex)
uniq := xs.toSet()
ordered := s.toList()
mp2 := mp.remove("a")
```

The function argument may also be a **named** unary `fun`:

```jul
fun double(n : Int) : Int = n + n
ys := xs.map(double)
```

Freestanding `map(xs, f)` from `julay.funlib.map` accepts a named fun or a lambda (lists and sets only). Prefer the method form `.map`.

## Guards

Higher-order calls that only depend on concrete process state are encoded by evaluating the Kotlin form and embedding the result in Z3 (so patterns like `mp.keys.filter(...).length` work in guards). Calls that depend on **symbolic action arguments** are rejected in guards. Set `.associateWith` uses that same embed-or-reject policy; there is no symbolic SMT array comprehension.

For **TLA+ / TLC**, list and set `.map` / `.filter` / `.length` / `.toSet` / `.toList`, set `.associateWith`, and map `.remove` are emitted (Julay list indexes already match TLA `Sequences`); `.fold` and map HOFs are not — see [Specifications — TLA+ translation limits](specifications.md#tla-translation-limits). `.toList` order is unspecified in TLC (`SetToSeq` via `CHOOSE`). `allDistinct(xs)` emits `Len(xs) = Cardinality(Range(xs))`. Set `.associateWith(n -> e)` emits `[__k \in S |-> e]`. Map `.remove(k)` emits `[__k \in DOMAIN mp \ {k} |-> mp[__k]]`.

List indexing throws on out-of-bounds. Map reads panic in Go / domain-error in TLA+ when the key is missing (same hard failure on both backends).

## See also

- [Types and expressions](types-and-expressions.md)
- [Standard library](standard-library.md) — funlib `listOf` / `setOf` / `mapOf` / `splice` / `length` / `map` / `allDistinct`
- [Reference](reference.md)
- [List server example](../examples/list-server.md)
- Regression coverage: [`regression/input/list/`](../../regression/input/list/), [`map/`](../../regression/input/map/), [`set/`](../../regression/input/set/), [`expr/`](../../regression/input/expr/)
