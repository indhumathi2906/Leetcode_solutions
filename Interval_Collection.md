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
