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
