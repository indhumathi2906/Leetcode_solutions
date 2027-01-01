# Prefix Modulo Hashing & Difference Arrays Study Guide

A structured 5-problem collection mastering modular prefix invariance, earliest-vs-latest index retention, zero-boxing offset tables, and `O(1)` range delta accumulation in Java.

## Complexity & Pattern Matrix

| Problem | Pattern | Time | Space |
|---|---|---|---|
| [523. Continuous Subarray Sum](https://leetcode.com/problems/continuous-subarray-sum/) | Prefix Modulo HashMap (Earliest Index) | `O(N)` | `O(min(N, k))` |
| [974. Subarray Sums Divisible by K](https://leetcode.com/problems/subarray-sums-divisible-by-k/) | Signed-Safe `int[k]` Remainder Bucket | `O(N)` | `O(k)` |
| [525. Contiguous Array](https://leetcode.com/problems/contiguous-array/) | `0 -> -1` Balance Mapping (`2N+1` Array) | `O(N)` | `O(N)` |
| [1590. Make Sum Divisible by P](https://leetcode.com/problems/make-sum-divisible-by-p/) | Prefix Modulo Map (Latest Index Shortest) | `O(N)` | `O(min(N, p))` |
| [1109. Corporate Flight Bookings](https://leetcode.com/problems/corporate-flight-bookings/) | In-Place 1D Difference Array + Prefix | `O(B + N)` | `O(1)` aux |
