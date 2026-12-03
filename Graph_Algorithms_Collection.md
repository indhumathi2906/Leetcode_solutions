# Graph Algorithms Collection (5 Classic Problems)

A structured collection of 5 foundational graph problems in Java covering grid traversal, topological sorting, deep graph cloning, weighted shortest paths, and multi-source BFS.

## Problem Index & Complexity Matrix

| # | Problem | Solution File | Core Pattern | Time | Space |
|---|---|---|---|---|---|
| **P1** | [200. Number of Islands](https://leetcode.com/problems/number-of-islands/) | [`Graph_P1_NumberOfIslands.java`](./Graph_P1_NumberOfIslands/Graph_P1_NumberOfIslands.java) | DFS, BFS, Union-Find | $O(M \cdot N)$ | $O(M \cdot N)$ |
| **P2** | [207. Course Schedule](https://leetcode.com/problems/course-schedule/) | [`Graph_P2_CourseSchedule.java`](./Graph_P2_CourseSchedule/Graph_P2_CourseSchedule.java) | Kahn's BFS, 3-Color DFS | $O(V + E)$ | $O(V + E)$ |
| **P3** | [133. Clone Graph](https://leetcode.com/problems/clone-graph/) | [`Graph_P3_CloneGraph.java`](./Graph_P3_CloneGraph/Graph_P3_CloneGraph.java) | DFS/BFS + HashMap | $O(V + E)$ | $O(V)$ |
| **P4** | [743. Network Delay Time](https://leetcode.com/problems/network-delay-time/) | [`Graph_P4_NetworkDelayTime.java`](./Graph_P4_NetworkDelayTime/Graph_P4_NetworkDelayTime.java) | Dijkstra, Bellman-Ford, Floyd-Warshall | $O(E \log V)$ | $O(V + E)$ |
| **P5** | [994. Rotting Oranges](https://leetcode.com/problems/rotting-oranges/) | [`Graph_P5_RottingOranges.java`](./Graph_P5_RottingOranges/Graph_P5_RottingOranges.java) | Multi-Source BFS, In-Place Wave | $O(M \cdot N)$ | $O(M \cdot N)$ |

## Pattern Breakdown & Study Notes

1. **Grid Flood-Fill & Disjoint Sets (Number of Islands)**:
   - Use DFS or BFS for fast in-place component counting.
   - Use Union-Find when the input grid must stay immutable or edges arrive dynamically.
2. **Directed Acyclic Graph Verification (Course Schedule)**:
   - Kahn's BFS tracks indegrees and produces a valid topological ordering when no cycle exists.
   - 3-color DFS detects back-edges (`state == 1`) directly on the active recursion stack.
3. **Cycle-Safe Deep Copying (Clone Graph)**:
   - Insert newly allocated nodes into the `visited` map *before* traversing neighbors so cycles resolve in $O(1)$.
4. **Weighted Shortest Paths (Network Delay Time)**:
   - Dijkstra's greedy relaxation with a min-heap handles non-negative weights efficiently in $O(E \log V)$.
   - Bellman-Ford generalizes to negative edges in $O(V \cdot E)$.
5. **Simultaneous Level-Order Expansion (Rotting Oranges)**:
   - Enqueue all initial sources (`2`) before starting BFS so every wave corresponds to exactly one elapsed minute.
