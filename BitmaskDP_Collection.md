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
