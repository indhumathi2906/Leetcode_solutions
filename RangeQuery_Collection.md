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
