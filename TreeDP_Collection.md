# Tree DP, Re-rooting & DAG DP Study Guide

A focused 5-problem collection mastering post-order subtree state tuples, 3-state greedy tree monitoring, two-pass tree re-rooting, and acyclic grid DP in Java.

## Complexity & Pattern Matrix

| Problem | Pattern | Time | Space |
|---|---|---|---|
| [337. House Robber III](https://leetcode.com/problems/house-robber-iii/) | Post-Order `{skip, take}` Pair DP | `O(N)` | `O(H)` |
| [968. Binary Tree Cameras](https://leetcode.com/problems/binary-tree-cameras/) | 3-State Bottom-Up Greedy / Exact DP | `O(N)` | `O(H)` |
| [834. Sum of Distances in Tree](https://leetcode.com/problems/sum-of-distances-in-tree/) | Two-Pass Tree Re-rooting DP | `O(N)` | `O(N)` |
| [543. Diameter of Binary Tree](https://leetcode.com/problems/diameter-of-binary-tree/) | Subtree Height + Global Span Update | `O(N)` | `O(H)` |
| [329. Longest Increasing Path in a Matrix](https://leetcode.com/problems/longest-increasing-path-in-a-matrix/) | DAG Memo DFS / Kahn's Topological BFS | `O(R * C)` | `O(R * C)` |
