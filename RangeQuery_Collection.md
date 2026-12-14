# Segment Tree & Fenwick Tree Range Queries Study Guide

A focused 5-problem collection covering Fenwick Trees (BIT), iterative and lazy Segment Trees, coordinate compression, dynamic implicit trees, and merge-sort inversion counting in Java.

## Complexity & Pattern Matrix

| Problem | Pattern | Time | Space |
|---|---|---|---|
| [307. Range Sum Query - Mutable](https://leetcode.com/problems/range-sum-query-mutable/) | Fenwick Tree / Iterative SegTree / Sqrt | `O(log N)` query & update | `O(N)` |
| [315. Count of Smaller Numbers After Self](https://leetcode.com/problems/count-of-smaller-numbers-after-self/) | Coordinate-Compressed BIT / Merge Sort | `O(N log N)` | `O(N)` |
| [715. Range Module](https://leetcode.com/problems/range-module/) | `TreeMap` Intervals / Lazy Dynamic SegTree | `O(log N)` amortized | `O(N)` |
| [493. Reverse Pairs](https://leetcode.com/problems/reverse-pairs/) | Modified Merge Sort / Compressed BIT | `O(N log N)` | `O(N)` |
| [699. Falling Squares](https://leetcode.com/problems/falling-squares/) | Compressed Lazy Max SegTree / Linear Scan | `O(N log N)` | `O(N)` |

## Key Mental Models

1. **Fenwick Tree (Binary Indexed Tree) Bit Trick:** `i & -i` isolates the lowest set bit. Point updates climb via `i += i & -i` while prefix sums descend via `i -= i & -i`. Always 1-indexed (`bit[1..n]`).
2. **Coordinate Compression:** When values reach `10^9` or go negative, sort unique values (including any derived query targets like `2L * nums[i]` or `[left, left + side - 1]`) and map via `Arrays.binarySearch` / `lowerBound` to compact `[0..M-1]` indices.
3. **Closed vs Half-Open Range Endpoints:** For square drops (`Falling Squares`), compressing `[left, left + side - 1]` guarantees touching squares `[1, 3)` and `[3, 5)` occupy disjoint discrete slots `[1..2]` and `[3..4]`.
4. **Lazy Propagation vs TreeMap:** Sparse range-set/clear queries over `[0, 10^9)` can either merge disjoint half-open intervals inside a `TreeMap` or allocate children lazily in an implicit Segment Tree.
