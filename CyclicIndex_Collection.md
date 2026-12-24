# Cyclic Sort, Pigeonhole & In-Place Indexing Study Guide

A structured 5-problem collection mastering `O(1)`-space array-as-hash-table encodings, Floyd functional-graph cycle detection, and permutation cycle decomposition in Java.

## Complexity & Pattern Matrix

| Problem | Pattern | Time | Extra Space |
|---|---|---|---|
| [41. First Missing Positive](https://leetcode.com/problems/first-missing-positive/) | Cyclic Home Swap (`v -> v - 1`) / Sign Marking | `O(N)` | `O(1)` |
| [287. Find the Duplicate Number](https://leetcode.com/problems/find-the-duplicate-number/) | Floyd's Cycle Entry / Pigeonhole BS | `O(N)` | `O(1)` |
| [442. Find All Duplicates in an Array](https://leetcode.com/problems/find-all-duplicates-in-an-array/) | In-Place Sign Flipping / Modulo Offset | `O(N)` | `O(1)` |
| [448. Find All Disappeared Numbers](https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/) | In-Place Negation / Cyclic Placement | `O(N)` | `O(1)` |
| [765. Couples Holding Hands](https://leetcode.com/problems/couples-holding-hands/) | Greedy `x ^ 1` Index Swap / DSU Cycles | `O(N)` | `O(N)` |
