# Intervals, Sweep Line & Scheduling Study Guide

A focused 5-problem collection covering interval insertion, greedy activity selection, overflow-safe stabbing points, sweep-line concurrency, and weighted interval DP in Java.

## Complexity & Pattern Matrix

| Problem | Pattern | Time | Space |
|---|---|---|---|
| [57. Insert Interval](https://leetcode.com/problems/insert-interval/) | 3-Phase Linear Scan / Binary Search | `O(N)` | `O(N)` |
| [435. Non-overlapping Intervals](https://leetcode.com/problems/non-overlapping-intervals/) | Greedy Sort by End / DP | `O(N log N)` | `O(1)` / `O(N)` |
| [452. Minimum Number of Arrows to Burst Balloons](https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/) | Greedy Stabbing + Safe Compare | `O(N log N)` | `O(1)` |
| [253. Meeting Rooms II](https://leetcode.com/problems/meeting-rooms-ii/) | Chronological Two-Pointer Sweep / Min-Heap | `O(N log N)` | `O(N)` |
| [1235. Maximum Profit in Job Scheduling](https://leetcode.com/problems/maximum-profit-in-job-scheduling/) | Weighted Interval DP + Binary Search | `O(N log N)` | `O(N)` |

## Key Mental Models

1. **Sort by End Time for Greedy Scheduling:** When maximizing the count of disjoint intervals (LC 435) or minimizing stabbing points (LC 452), sorting by `end` ascending commits to the earliest-finishing constraint first, leaving maximum remaining timeline.
2. **Overflow-Safe Comparators:** Always prefer `Integer.compare(a[1], b[1])` instead of `a[1] - b[1]` when coordinates span negative and positive `Integer.MAX_VALUE` bounds (LC 452).
3. **Boundary Equality Matters:**
   - Meeting rooms / disjoint activity selection: touching endpoints `[1, 2]` and `[2, 3]` do **not** overlap (`start >= prevEnd`), so check `starts[s] < ends[e]` strictly before allocating a new room.
   - Balloon bursting / interval merging: touching endpoints **do** share a coordinate (`nextStart <= activeEnd`).
4. **Weighted Intervals Need DP:** Once intervals carry arbitrary weights (LC 1235), greedy end-sorting fails; sort by `end` and combine `dp[i + 1] = max(dp[i], profit[i] + dp[lastCompatible])` via binary search (or sweep forward with a min-heap).
