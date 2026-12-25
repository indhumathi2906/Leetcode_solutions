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
