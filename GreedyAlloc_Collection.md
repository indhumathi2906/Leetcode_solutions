# Greedy Scheduling & Dual-Heap Allocation Study Guide

A structured 5-problem collection mastering max-frequency slot framing, bidirectional neighbor slopes, parity interleaving, capital-unlocked profit heaps, and bottleneck ratio minimization in Java.

## Complexity & Pattern Matrix

| Problem | Pattern | Time | Space |
|---|---|---|---|
| [621. Task Scheduler](https://leetcode.com/problems/task-scheduler/) | Max-Freq Frame Math / Cooldown Heap | `O(T)` | `O(1)` |
| [135. Candy](https://leetcode.com/problems/candy/) | Two-Pass Left/Right Slopes / `O(1)` Peak Count | `O(N)` | `O(N)` / `O(1)` |
| [767. Reorganize String](https://leetcode.com/problems/reorganize-string/) | Even/Odd Parity Placement / Max-Heap | `O(N)` | `O(N)` |
| [502. IPO](https://leetcode.com/problems/ipo/) | Monotonic Unlock Pointer + Profit Max-Heap | `O(N log N)` | `O(N)` |
| [857. Minimum Cost to Hire K Workers](https://leetcode.com/problems/minimum-cost-to-hire-k-workers/) | Wage/Quality Ratio Sort + K-Size Max-Heap | `O(N log N)` | `O(N)` |

## Key Mental Models

1. **Frame Bottleneck vs Capacity Saturation (LC 621, LC 767):** Both problems pivot around `maxFreq`. When `maxFreq` items dictate frame width (`(maxFreq - 1) * (n + 1) + ties`), extra items either fill empty frame gaps seamlessly (`Math.max(len, framed)`) or guarantee non-adjacency iff `maxFreq <= (n + 1) / 2`.
2. **Bidirectional Neighborhood Constraints (LC 135):** Splitting `candies[i] > candies[i - 1]` (left pass) and `candies[i] > candies[i + 1]` (right pass with `Math.max`) decouples left and right dependencies into two linear scans.
3. **Sorted Threshold + Priority Queue Window (LC 502, LC 857):** Whenever one variable imposes an admission threshold (`capital[i] <= w`, or `ratio[i] <= currentMaxRatio`), sort candidates by that threshold ascending so a single pointer monotonically unlocks items into a max-heap optimizing the second objective (highest profit or smallest `k`-sum quality).
4. **Exact Rational Sorting via Cross-Multiplication (LC 857):** Comparing `wage[a] * quality[b]` vs `wage[b] * quality[a]` in 64-bit `long` guarantees exact ordering with zero floating-point precision bias.
