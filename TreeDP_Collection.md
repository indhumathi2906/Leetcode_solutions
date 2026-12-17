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

## Key Mental Models

1. **Include / Exclude Subtree Tuples (LC 337):** Instead of overlapping grandchild calls with recursion exponential blowup, return a fixed 2-element state `[skipNode, takeNode]` upward in one post-order traversal.
2. **Minimum Subtree State Coverage (LC 968):** Every node needs one of three monitoring states (`UNCOVERED`, `HAS_CAMERA`, `COVERED`). Placing cameras at parents of uncovered nodes instead of leaves minimizes total cameras greedily.
3. **Tree Re-rooting Equation (LC 834):** Knowing `ans[u]` (root `u`) and subtree sizes `count[v]`, moving the root across edge `(u, v)` brings `count[v]` nodes one step closer and pushes `N - count[v]` nodes one step farther: `ans[v] = ans[u] - count[v] + (N - count[v])`.
4. **Implicit Acyclic Graphs (LC 329):** Strict inequality transitions (`nextVal > currVal`) ensure cycles cannot exist, turning any 2D grid into a DAG solvable cleanly by memoized DFS, Kahn's topological peeling, or descending value sort.
