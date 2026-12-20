# Game Theory, Minimax & Retrograde BFS Study Guide

A structured 5-problem collection mastering zero-sum score-margin DP, impartial P/N-position propagation, bitmask negamax search, and cyclic retrograde topological analysis in Java.

## Complexity & Pattern Matrix

| Problem | Pattern | Time | Space |
|---|---|---|---|
| [486. Predict the Winner](https://leetcode.com/problems/predict-the-winner/) | 1D Rolling Interval Score-Delta DP | `O(N^2)` | `O(N)` |
| [1140. Stone Game II](https://leetcode.com/problems/stone-game-ii/) | Suffix-Sum Zero-Sum Minimax DP | `O(N^3)` | `O(N^2)` |
| [1510. Stone Game IV](https://leetcode.com/problems/stone-game-iv/) | Forward P-Position Impartial Game DP | `O(N sqrt(N))` | `O(N)` |
| [464. Can I Win](https://leetcode.com/problems/can-i-win/) | Bitmask Negamax + Parity Guard | `O(M * 2^M)` | `O(2^M)` |
| [913. Cat and Mouse](https://leetcode.com/problems/cat-and-mouse/) | Retrograde Out-Degree Game State BFS | `O(N^3)` | `O(N^2)` |

## Key Mental Models

1. **Zero-Sum Score Difference Formulation (LC 486, LC 1140):** Modeling `dp[state] = best(playerScore - opponentScore)` or `suffixSum[i] - min_move(dp[nextState])` collapses two alternating players into one symmetric recurrence.
2. **P-Position vs N-Position Propagation (LC 1510):** A state is Losing (`P`) only when *every* legal transition lands in a Winning (`N`) state. Conversely, a single transition to a Losing state makes the parent Winning (`N`).
3. **Mask Uniquely Encodes Remaining Target (LC 464):** In `Can I Win`, the sum of set bits in `usedMask` already determines `desiredTotal - usedSum`, so the memo cache only needs `[1 << M]` rather than `(mask, remTotal)`.
4. **Why Top-Down Memo Fails on Cyclic Games (LC 913):** Because Cat & Mouse graphs contain cycles (draws), DFS recursion risks prematurely caching temporary loops. Initializing terminal wins (`mouse == 0` or `cat == mouse`) and counting out-degrees backward via BFS classifies wins cleanly while leaving cyclic equilibrium states as `DRAW (0)`.
