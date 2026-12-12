# Union-Find & Advanced Graph Algorithms Study Guide

A structured 5-problem collection covering Disjoint Set Union (DSU), Minimum Spanning Trees (Prim & Kruskal), Min-Max Path Search, and Edge-Bounded Shortest Paths in Java.

## Complexity & Pattern Matrix

| Problem | Pattern | Time | Space |
|---|---|---|---|
| [684. Redundant Connection](https://leetcode.com/problems/redundant-connection/) | DSU Cycle Detection / Leaf Peel | `O(N * alpha(N))` | `O(N)` |
| [721. Accounts Merge](https://leetcode.com/problems/accounts-merge/) | DSU Equivalence Classes / Graph DFS | `O(E log E)` | `O(E)` |
| [1584. Min Cost to Connect All Points](https://leetcode.com/problems/min-cost-to-connect-all-points/) | Dense Prim's MST / Kruskal DSU | `O(N^2)` | `O(N)` |
| [778. Swim in Rising Water](https://leetcode.com/problems/swim-in-rising-water/) | Min-Max Dijkstra / Rising DSU / Binary Search | `O(N^2 log N)` | `O(N^2)` |
| [787. Cheapest Flights Within K Stops](https://leetcode.com/problems/cheapest-flights-within-k-stops/) | K+1 Bellman-Ford / Hop-Pruned Dijkstra | `O(K * E)` | `O(N)` |
