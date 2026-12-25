package StockDP_P4_BuySellStockCooldown;

import java.util.*;

/**
 * LeetCode 309: Best Time to Buy and Sell Stock with Cooldown
 * Unlimited transactions, except after selling you must wait at least 1 cooldown day
 * before buying again.
 */
public class StockDP_P4_BuySellStockCooldown {

    /**
     * Approach 1: 3-State Finite State Machine (`hold`, `sold`, `rest`).
     * `sold` = sold today (enters cooldown); `rest` = cash without selling today.
     * Time Complexity: O(N), Space Complexity: O(1).
     */
    public int maxProfit(int[] prices) {
        if (prices == null || prices.length <= 1) return 0;
        int hold = -prices[0];
        int sold = 0;
        int rest = 0;

        for (int i = 1; i < prices.length; i++) {
            int prevSold = sold;
            sold = hold + prices[i];
            // Buying is strictly permitted from `rest`, never directly from `prevSold`
            hold = Math.max(hold, rest - prices[i]);
            rest = Math.max(rest, prevSold);
        }
        return Math.max(sold, rest);
    }

    /**
     * Approach 2: General `c`-Day Cooldown Tabular DP (`c = 1` Here).
     * Explicit arrays make arbitrary multi-day cooldowns trivial to parameterize.
     */
    public int maxProfitGeneralizedCooldown(int[] prices, int cooldownDays) {
        if (prices == null || prices.length <= 1) return 0;
        int n = prices.length;
        int[] cash = new int[n];
        int[] hold = new int[n];
        hold[0] = -prices[0];

        for (int i = 1; i < n; i++) {
            cash[i] = Math.max(cash[i - 1], hold[i - 1] + prices[i]);
            int eligibleCash = (i - cooldownDays - 1 >= 0) ? cash[i - cooldownDays - 1] : 0;
            hold[i] = Math.max(hold[i - 1], eligibleCash - prices[i]);
        }
        return cash[n - 1];
    }

    /**
     * Approach 3: Top-Down Memoized Search (`memo[day][holding]`).
     */
    public int maxProfitMemo(int[] prices) {
        if (prices == null || prices.length <= 1) return 0;
        Integer[][] memo = new Integer[prices.length][2];
        return dfs(prices, 0, 0, memo);
    }

    private int dfs(int[] prices, int day, int holding, Integer[][] memo) {
        if (day >= prices.length) return 0;
        if (memo[day][holding] != null) return memo[day][holding];

        int doNothing = dfs(prices, day + 1, holding, memo);
        int doAction;
        if (holding == 0) {
            doAction = -prices[day] + dfs(prices, day + 1, 1, memo);
        } else {
            // Selling skips day + 1 directly to day + 2 to enforce mandatory 1-day cooldown
            doAction = prices[day] + dfs(prices, day + 2, 0, memo);
        }
        memo[day][holding] = Math.max(doNothing, doAction);
        return memo[day][holding];
    }

    /**
     * Helper: Reconstruct daily action sequence ("BUY", "SELL", "COOLDOWN/REST").
     */
    public List<String> traceActionPlan(int[] prices) {
        List<String> plan = new ArrayList<>();
        if (prices == null || prices.length == 0) return plan;
        int n = prices.length;
        Integer[][] memo = new Integer[n][2];
        dfs(prices, 0, 0, memo);

        int day = 0, holding = 0;
        while (day < n) {
            int skip = (day + 1 < n) ? dfs(prices, day + 1, holding, memo) : 0;
            int act = (holding == 0)
                    ? -prices[day] + dfs(prices, day + 1, 1, memo)
                    : prices[day] + dfs(prices, day + 2, 0, memo);
            if (act > skip) {
                if (holding == 0) {
                    plan.add("BUY@" + prices[day]);
                    holding = 1;
                    day++;
                } else {
                    plan.add("SELL@" + prices[day]);
                    if (day + 1 < n) plan.add("COOLDOWN");
                    holding = 0;
                    day += 2;
                }
            } else {
                plan.add("REST");
                day++;
            }
        }
        return plan;
    }

    public static void main(String[] args) {
        StockDP_P4_BuySellStockCooldown solver = new StockDP_P4_BuySellStockCooldown();
        int[] prices = {1, 2, 3, 0, 2};
        System.out.println("3-State FSM: " + solver.maxProfit(prices));
        System.out.println("Generalized (1-day): "
                + solver.maxProfitGeneralizedCooldown(prices, 1));
        System.out.println("Memoized DFS: " + solver.maxProfitMemo(prices));
        System.out.println("Action Trace: " + solver.traceActionPlan(prices));
    }
}
