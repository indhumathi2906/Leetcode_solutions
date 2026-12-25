# Stock Trading & Finite State Machine DP Study Guide

A focused 5-problem collection mastering unified `hold`/`cash` state machines, `K`-transaction rolling compression, cooldown transitions, and fee hysteresis in Java.

## Complexity & Pattern Matrix

| Problem | Pattern | Time | Space |
|---|---|---|---|
| [122. Best Time to Buy and Sell Stock II](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/) | Greedy Slope Sum / 2-State FSM | `O(N)` | `O(1)` |
| [123. Best Time to Buy and Sell Stock III](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/) | 4-State FSM / Prefix-Suffix Peak DP | `O(N)` | `O(1)` |
| [188. Best Time to Buy and Sell Stock IV](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iv/) | Rolling `O(K)` DP + `N/2` Greedy Cutoff | `O(N * min(K, N/2))` | `O(min(K, N/2))` |
| [309. Best Time to Buy and Sell Stock with Cooldown](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-cooldown/) | 3-State FSM (`hold, sold, rest`) | `O(N)` | `O(1)` |
| [714. Best Time to Buy and Sell Stock with Fee](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-transaction-fee/) | 2-State Fee FSM / Effective-Buy Greedy | `O(N)` | `O(1)` |

## Key Mental Models

1. **Unified Stock DP Equation:** Every stock variant models `(day, remainingTrades, holdingBit)`:
   - Holding -> stay holding or buy (`restCash - price`)
   - Not holding -> stay flat or sell (`hold + price - fee`)
2. **Transaction Count Pruning (`K >= N / 2`):** Since each profit-making transaction needs at least 2 distinct days (`buy` then `sell`), any `K >= floor(N / 2)` behaves identically to unlimited transactions (`Stock II`), eliminating `O(N * K)` memory blowups.
3. **Cooldown Separates Cash Into Two States (`sold` vs `rest`):** Splitting `cash` into `sold` (just sold today, must cool down tomorrow) and `rest` (eligible to buy immediately) preserves `O(1)` space complexity without indexing `dp[i - 2]`.
4. **Hysteresis Fee Tracking (LC 714):** Updating `effectiveBuy = price` on partial profits lets rising trends extend without prematurely paying extra fees unless prices drop by more than `fee`.
