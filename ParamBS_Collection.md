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
