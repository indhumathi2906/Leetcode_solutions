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
