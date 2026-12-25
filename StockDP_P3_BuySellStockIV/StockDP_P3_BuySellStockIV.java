package StockDP_P3_BuySellStockIV;

import java.util.*;

/**
 * LeetCode 188: Best Time to Buy and Sell Stock IV
 * Maximize profit with at most k non-overlapping buy/sell transactions.
 */
public class StockDP_P3_BuySellStockIV {

    private int unlimitedTradesProfit(int[] prices) {
        int sum = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[i - 1]) sum += prices[i] - prices[i - 1];
        }
        return sum;
    }

    /**
     * Approach 1: Space-Optimized O(K) Rolling Buy/Sell Arrays.
     * Falls back to O(N) greedy capture whenever k >= prices.length / 2.
     * Time Complexity: O(N * min(K, N/2)), Space Complexity: O(min(K, N/2)).
     */
    public int maxProfit(int k, int[] prices) {
        if (k <= 0 || prices == null || prices.length <= 1) return 0;
        int n = prices.length;
        if (k >= n / 2) return unlimitedTradesProfit(prices);

        int[] buy = new int[k + 1];
        int[] sell = new int[k + 1];
        Arrays.fill(buy, Integer.MIN_VALUE / 2);

        for (int price : prices) {
            for (int t = 1; t <= k; t++) {
                buy[t] = Math.max(buy[t], sell[t - 1] - price);
                sell[t] = Math.max(sell[t], buy[t] + price);
            }
        }
        return sell[k];
    }

    /**
     * Approach 2: Explicit 2D Transaction Table DP (`dp[t][day]`).
     * Supports backtracking exact transaction intervals afterward.
     */
    public int maxProfit2D(int k, int[] prices) {
        if (k <= 0 || prices == null || prices.length <= 1) return 0;
        int n = prices.length;
        if (k >= n / 2) return unlimitedTradesProfit(prices);

        int[][] dp = new int[k + 1][n];
        for (int t = 1; t <= k; t++) {
            int bestPrev = -prices[0];
            for (int d = 1; d < n; d++) {
                dp[t][d] = Math.max(dp[t][d - 1], prices[d] + bestPrev);
                bestPrev = Math.max(bestPrev, dp[t - 1][d] - prices[d]);
            }
        }
        return dp[k][n - 1];
    }
}
