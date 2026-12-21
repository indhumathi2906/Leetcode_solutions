# Data Structure Design & Versioning Systems Study Guide

A focused 5-problem collection mastering `O(1)` eviction buckets, swap-with-last multiset indexing, immutable versioned timelines, and lazy-deletion priority streams in Java.

## Complexity & Pattern Matrix

| Problem | Pattern | Key Operations Complexity | Space |
|---|---|---|---|
| [460. LFU Cache](https://leetcode.com/problems/lfu-cache/) | Dual Map + Frequency Doubly-Linked Buckets | `get`/`put`: `O(1)` | `O(C)` |
| [381. RandomizedCollection](https://leetcode.com/problems/insert-delete-getrandom-o1-duplicates-allowed/) | `ArrayList` Swap-Last + `LinkedHashSet` Index Map | `insert`/`remove`/`getRandom`: `O(1)` avg | `O(N)` |
| [981. Time Based Key-Value Store](https://leetcode.com/problems/time-based-key-value-store/) | Monotonic Version List + Binary Search | `set`: `O(1)`, `get`: `O(log N)` | `O(N)` |
| [1146. Snapshot Array](https://leetcode.com/problems/snapshot-array/) | Per-Index Coalesced History + Binary Search | `set`/`snap`: `O(1)`, `get`: `O(log S)` | `O(N + U)` |
| [2034. Stock Price Fluctuation](https://leetcode.com/problems/stock-price-fluctuation/) | Lazy-Deletion Dual Heaps / Frequency `TreeMap` | `update`/`max`/`min`: `O(log N)` | `O(N)` |

## Key Mental Models

1. **`O(1)` Multi-Bucket Eviction (LC 460):** Pair a `key -> Node` map with `freq -> DoublyLinkedList` buckets. When the sole key at `minFreq` promotes, increment `minFreq`; on fresh insertion, reset `minFreq = 1`.
2. **Order-Free `ArrayList` Deletion in `O(1)` (LC 381):** Swap any deleted element with `list.get(lastIdx)`, update index maps carefully (`add(newIdx)` *before* `remove(lastIdx)` so self-swap stays consistent), and pop the tail in `O(1)`.
3. **Copy-on-Write / Versioned History vs Full Array Cloning (LC 981, LC 1146):** Cloning a 50,000-element array on every `snap()` overflows memory; appending `(snapId, val)` solely at touched indices reduces space to `O(length + sets)` while keeping `snap()` strictly `O(1)`.
4. **Lazy Heap Deletion vs Eager `TreeMap` Refcounting (LC 2034):** Rather than searching inside a `PriorityQueue` (`O(N)` remove), push updated `{price, timestamp}` pairs and discard stale peaks lazily by checking `timestampToPrice.get(top[1]) != top[0]`.
