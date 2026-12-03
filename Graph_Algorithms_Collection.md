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
