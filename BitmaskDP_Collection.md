# Bitmask DP & State Compression Study Guide

A focused 5-problem collection mastering exponential subset states, `Integer.bitCount` pairing optimization, multi-source state BFS, and 64-bit solution-set packing in Java.

## Complexity & Pattern Matrix

| Problem | Pattern | Time | Space |
|---|---|---|---|
| [847. Shortest Path Visiting All Nodes](https://leetcode.com/problems/shortest-path-visiting-all-nodes/) | State BFS `(node, mask)` / Held-Karp TSP | `O(N * 2^N)` | `O(N * 2^N)` |
| [698. Partition to K Equal Sum Subsets](https://leetcode.com/problems/partition-to-k-equal-sum-subsets/) | Bucket-Modulo Bitmask DP / Pruned DFS | `O(N * 2^N)` | `O(2^N)` |
| [1125. Smallest Sufficient Team](https://leetcode.com/problems/smallest-sufficient-team/) | 0/1 Knapsack Over Skill Bitmasks | `O(P * 2^S)` | `O(2^S)` |
| [473. Matchsticks to Square](https://leetcode.com/problems/matchsticks-to-square/) | Edge-Residual Bitmask DP / Symmetry DFS | `O(N * 2^N)` | `O(2^N)` |
| [1879. Minimum XOR Sum of Two Arrays](https://leetcode.com/problems/minimum-xor-sum-of-two-arrays/) | Popcount-Indexed Bitmask DP / Hungarian | `O(N * 2^N)` | `O(2^N)` |

## Key Mental Models

1. **Eliminate Redundant Index Dimension via `bitCount` (LC 1879):** When matching `nums1[0..n-1]` sequentially against unused subsets of `nums2`, `i = Integer.bitCount(mask)` removes the `i` dimension from `dp[i][mask]`, shrinking memory by a factor of `N`.
2. **Modular Subset Sum State (LC 698, LC 473):** Partitioning elements sequentially into identical buckets of size `T` only requires tracking `dp[mask] % T` (remaining space in the active bucket) instead of tracking `K` separate bucket totals.
3. **Bitset-Packed Solution Reconstruction (LC 1125):** Storing selected team member indices inside a `long` bitmask gives `O(1)` cloning and union (`teamDp[cur] | (1L << p)`) whenever `people.size() <= 60`.
4. **State Graph Revisited Nodes (LC 847):** Graphs where nodes can be revisited turn cyclic walks into a shortest-path DAG/BFS over pairs `(currentNode, visitedBitmask)`.
