# Advanced Graphs, Bridges & Eulerian Paths Study Guide

A structured 5-problem collection covering Tarjan's bridge detection, Hierholzer's Eulerian path construction, topological dictionary inference, bidirectional BFS, and budget-pruned state-space search in Java.

## Complexity & Pattern Matrix

| Problem | Pattern | Time | Space |
|---|---|---|---|
| [1192. Critical Connections](https://leetcode.com/problems/critical-connections-in-a-network/) | Tarjan `disc[]`/`low[]` Bridge DFS | `O(V + E)` | `O(V + E)` |
| [332. Reconstruct Itinerary](https://leetcode.com/problems/reconstruct-itinerary/) | Hierholzer's Post-Order Eulerian Path | `O(E log E)` | `O(E)` |
| [269. Alien Dictionary](https://leetcode.com/problems/alien-dictionary/) | Kahn's Topological BFS + Prefix Trap Guard | `O(TotalChars + E)` | `O(V + E)` |
| [127. Word Ladder](https://leetcode.com/problems/word-ladder/) | Bidirectional Smaller-Frontier BFS | `O(N * L^2)` | `O(N * L)` |
| [1293. Shortest Path with Obstacles](https://leetcode.com/problems/shortest-path-in-a-grid-with-obstacles-elimination/) | Remaining-Budget State BFS / A* | `O(R * C * K)` | `O(R * C)` |

## Key Mental Models

1. **Tarjan's Bridge Criterion (LC 1192):** During DFS, update `low[u] = min(low[u], disc[v])` for back-edges (not `low[v]`, which matters for articulation points!) and `low[u] = min(low[u], low[v])` for tree edges. Edge `(u, v)` is a critical bridge iff `low[v] > disc[u]`.
2. **Hierholzer's Dead-End Post-Order (LC 332):** Greedily traversing smallest unused edges may hit a dead end only when completing the suffix of the Eulerian path; pushing exhausted nodes to the front (`addFirst`) as recursion/stack unwinds constructs the valid path cleanly.
3. **Dictionary Prefix Invariant (LC 269):** An edge `a[j] -> b[j]` only arises at the *first* mismatching character between adjacent words, and `"abc"` preceding `"ab"` is immediately invalid regardless of cycle presence.
4. **Monotonic Budget Dominance Pruning (LC 1293):** Level-order BFS discovers cells in non-decreasing step count, so we never need a 3D `visited[r][c][k]` boolean array if we keep `maxRemK[r][c]` and prune whenever `nextK <= maxRemK[r][c]`.
