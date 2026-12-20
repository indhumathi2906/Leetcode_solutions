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
