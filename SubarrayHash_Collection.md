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

## Key Mental Models

1. **Earliest vs Latest Prefix Index Retention:**
   - **Maximize subarray length / enforce min length** (LC 523, LC 525): Store the key *only on first occurrence* (`putIfAbsent`) so `i - prevIdx` is as wide as possible.
   - **Minimize subarray length** (LC 1590): *Always overwrite* `map.put(curMod, i)` so `i - prevIdx` yields the tightest shortest window.
2. **Always Seed `(0 -> -1)` Before Iterating:** Any prefix starting from index `0` whose running value already matches the target condition (`mod == 0`) requires `-1` as the empty-prefix index (`i - (-1) = i + 1`).
3. **Negative Remainder Folding in Java:** Java's `%` operator keeps negative signs when dividends are negative (e.g., `-2 % 5 == -2`). Always normalize via `((sum % k) + k) % k` before indexing `int[k]` buckets (LC 974).
4. **Difference Array Algebra (LC 1109):** Adding `+delta` at `L` and `-delta` at `R + 1` makes every offline range addition strictly `O(1)` before one final prefix pass materializes exact point values.
