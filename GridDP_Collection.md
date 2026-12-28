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

## Key Mental Models

1. **Forward vs Reverse Grid Direction (LC 64 vs LC 174):** When optimal decisions depend on *future minimum survival thresholds* (such as never letting HP drop to `<= 0` in `Dungeon Game`), forward DP cannot reconcile "higher cumulative HP vs lower minimum initial HP." Solving backward from `(m-1, n-1)` reduces every room cleanly to `dp[r][c] = max(1, min(right, down) - cell)`.
2. **Saving `prevDiag` in `O(C)` Compression (LC 221):** Whenever a recurrence references `(r-1, c-1)` alongside `(r-1, c)` and `(r, c-1)`, capture the old `dp[c]` before overwriting it so diagonal history stays intact without a second array.
3. **Round-Trip Equivalence via Two Concurrent Walkers (LC 741):** Walking `(0,0)->(n-1,n-1)` then returning is isomorphic to two walkers both moving forward from `(0,0)` to `(n-1,n-1)` at identical step `t = r1 + c1 = r2 + c2`, preventing repeated collection of the same cell whenever `(r1, c1) == (r2, c2)`.
4. **Top-2 Column Tracking for Dense Matrix Steps (LC 931 / LC 1289):** Storing only `(best1, best2, best1Col)` drops non-adjacent row transition checks from `O(N)` down to `O(1)` per cell.
