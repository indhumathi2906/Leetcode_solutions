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

## Key Mental Models

1. **DSU Cycle Detection:** Adding edge `(u, v)` creates a cycle if and only if `find(u) == find(v)` beforehand. Path compression + union by rank keeps operations amortized `O(alpha(N))`.
2. **Dense vs Sparse MST:** On a complete graph (`N` points, `N(N-1)/2` edges), non-heap `O(N^2)` Prim's avoids allocating and sorting `O(N^2)` edges, beating Kruskal (`O(N^2 log N)`).
3. **Bottleneck Path Equivalence:** Minimizing the maximum edge/cell weight along a path can be solved equivalently by greedy Min-Max Dijkstra, Binary Search + BFS, or sorting edges/cells ascending into a DSU until `src` connects to `dst`.
4. **Hop-Bounded Shortest Paths:** Standard Dijkstra assumes optimal subpaths only minimize cost; adding a hop constraint `<= k + 1` makes cheaper multi-hop paths invalid. Copying the distance layer each round in Bellman-Ford enforces exact edge budgets cleanly.
