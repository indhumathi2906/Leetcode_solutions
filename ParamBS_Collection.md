# Binary Search on Answer & Parametric Optimization Study Guide

A focused 5-problem collection mastering monotonic feasibility predicates, lower-bound vs upper-bound midpoint biasing, and two-pointer window counting inside binary search in Java.

## Complexity & Pattern Matrix

| Problem | Pattern | Time | Space |
|---|---|---|---|
| [410. Split Array Largest Sum](https://leetcode.com/problems/split-array-largest-sum/) | Minimize Feasible Max Sum / Partition DP | `O(N log Sum)` | `O(1)` |
| [875. Koko Eating Bananas](https://leetcode.com/problems/koko-eating-bananas/) | Minimize Feasible Rate / Tight Ceil Bounds | `O(N log Max)` | `O(1)` |
| [1011. Capacity To Ship Packages](https://leetcode.com/problems/capacity-to-ship-packages-within-d-days/) | Minimize Feasible Capacity / Prefix Jump | `O(N log Sum)` | `O(1)` |
| [1552. Magnetic Force Between Two Balls](https://leetcode.com/problems/magnetic-force-between-two-balls/) | Maximize Feasible Min Spacing (Upper-Bias) | `O(N log N + N log Span)` | `O(1)` |
| [719. Find K-th Smallest Pair Distance](https://leetcode.com/problems/find-k-th-smallest-pair-distance/) | Binary Search + Sliding Window Pair Count | `O(N log N + N log Span)` | `O(1)` |

## Key Mental Models

1. **Min-Max vs Max-Min Template:**
   - **Minimize-Feasible** (LC 410, 875, 1011, 719): `mid = lo + (hi - lo) / 2`; if `feasible(mid)` set `hi = mid`, else `lo = mid + 1`. Converges to the *first* `true` answer.
   - **Maximize-Feasible** (LC 1552): `mid = lo + (hi - lo + 1) / 2`; if `feasible(mid)` set `lo = mid`, else `hi = mid - 1`. The `+ 1` prevents infinite loops when `hi == lo + 1`.
2. **Tighten `[lo, hi]` Analytically Before Searching:** Partitioning capacity cannot drop below `max(element)` or `ceil(total / parts)` (LC 410, 1011), and `m` balls across `[min, max]` cannot space farther apart than `(max - min) / (m - 1)` (LC 1552).
3. **K-th Order Statistic by Counting `<= mid`:** Finding the `k`-th smallest pair difference without enumerating `O(N^2)` pairs is equivalent to finding the smallest `mid` such that `countPairsWithDiffAtMost(mid) >= k` (LC 719).
4. **Integer Ceiling Without Floating Point:** Always compute `ceil(p / speed)` using `(p + speed - 1L) / speed` to avoid `double` rounding edge cases.
