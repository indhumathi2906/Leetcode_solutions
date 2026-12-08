# Monotonic Stack & Greedy Collection (5 Classic Problems)

A structured collection of 5 essential monotonic stack and greedy interval/horizon problems in Java.

## Problem Index & Complexity Matrix

| # | Problem | Solution File | Core Pattern | Time | Space |
|---|---|---|---|---|---|
| **P1** | [739. Daily Temperatures](https://leetcode.com/problems/daily-temperatures/) | [`StackGreedy_P1_DailyTemperatures.java`](./StackGreedy_P1_DailyTemperatures/StackGreedy_P1_DailyTemperatures.java) | Decreasing Stack, Jump Table | $O(N)$ | $O(N)$ / $O(1)$ |
| **P2** | [84. Largest Rectangle in Histogram](https://leetcode.com/problems/largest-rectangle-in-histogram/) | [`StackGreedy_P2_LargestRectangleInHistogram.java`](./StackGreedy_P2_LargestRectangleInHistogram/StackGreedy_P2_LargestRectangleInHistogram.java) | Increasing Stack + Sentinel, Jump Arrays | $O(N)$ | $O(N)$ |
| **P3** | [56. Merge Intervals](https://leetcode.com/problems/merge-intervals/) | [`StackGreedy_P3_MergeIntervals.java`](./StackGreedy_P3_MergeIntervals/StackGreedy_P3_MergeIntervals.java) | Sort-by-Start Greedy, Two-Array Sweep | $O(N \log N)$ | $O(N)$ |
| **P4** | [45. Jump Game II](https://leetcode.com/problems/jump-game-ii/) | [`StackGreedy_P4_JumpGameII.java`](./StackGreedy_P4_JumpGameII/StackGreedy_P4_JumpGameII.java) | Greedy Horizon BFS, Bottom-Up DP | $O(N)$ | $O(1)$ |
| **P5** | [134. Gas Station](https://leetcode.com/problems/gas-station/) | [`StackGreedy_P5_GasStation.java`](./StackGreedy_P5_GasStation/StackGreedy_P5_GasStation.java) | Greedy Deficit Reset, Min-Prefix Valley | $O(N)$ | $O(1)$ |
