# 2D Grid & Matrix Dynamic Programming Study Guide

A focused 5-problem collection mastering rolling-array compression (`O(C)` space), reverse survival transitions, diagonal predecessor caching, and synchronized dual-walker 3D DP in Java.

## Complexity & Pattern Matrix

| Problem | Pattern | Time | Space |
|---|---|---|---|
| [64. Minimum Path Sum](https://leetcode.com/problems/minimum-path-sum/) | Forward 1D Rolling Grid DP | `O(R * C)` | `O(C)` |
| [174. Dungeon Game](https://leetcode.com/problems/dungeon-game/) | Reverse Bottom-Right-to-Top-Left DP | `O(R * C)` | `O(C)` |
| [221. Maximal Square](https://leetcode.com/problems/maximal-square/) | `prevDiag` 1D Square Side DP | `O(R * C)` | `O(C)` |
| [741. Cherry Pickup](https://leetcode.com/problems/cherry-pickup/) | Synchronized Dual-Walker `t = r + c` DP | `O(N^3)` | `O(N^2)` rolled |
| [931. Minimum Falling Path Sum](https://leetcode.com/problems/minimum-falling-path-sum/) | Row-to-Row Double-Buffered DP / Top-2 | `O(N^2)` | `O(N)` |
