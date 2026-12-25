package StockDP_P2_BuySellStockIII;

import java.util.*;

/**
 * LeetCode 123: Best Time to Buy and Sell Stock III
 * Maximize profit completing at most 2 non-overlapping buy/sell transactions.
 */
public class StockDP_P2_BuySellStockIII {

    /**
     * Approach 1: Four-State Finite Machine (`buy1`, `sell1`, `buy2`, `sell2`).
     * Captures up to two non-overlapping trades in a single forward pass with O(1) extra space.
     * Time Complexity: O(N), Space Complexity: O(1).
     */
    public int maxProfit(int[] prices) {
        if (prices == null || prices.length <= 1) return 0;
        int buy1 = Integer.MIN_VALUE;
        int sell1 = 0;
        int buy2 = Integer.MIN_VALUE;
        int sell2 = 0;

        for (int price : prices) {
            buy1 = Math.max(buy1, -price);
            sell1 = Math.max(sell1, buy1 + price);
            // Reinvest proceeds from 1st completed trade into 2nd buy position
            buy2 = Math.max(buy2, sell1 - price);
            sell2 = Math.max(sell2, buy2 + price);
        }
        return sell2;
    }

    /**
     * Approach 2: Bidirectional Prefix-Suffix Peak Split DP.
     * Computes max 1-trade profit in [0..i] from left and [i..n-1] from right, then takes max sum.
     * Time Complexity: O(N), Space Complexity: O(N).
     */
    public int maxProfitBidirectional(int[] prices) {
        if (prices == null || prices.length <= 1) return 0;
        int n = prices.length;
        int[] leftProfit = new int[n];
        int minPrice = prices[0];
        for (int i = 1; i < n; i++) {
            minPrice = Math.min(minPrice, prices[i]);
            leftProfit[i] = Math.max(leftProfit[i - 1], prices[i] - minPrice);
        }

        int[] rightProfit = new int[n];
        int maxPrice = prices[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            maxPrice = Math.max(maxPrice, prices[i]);
            rightProfit[i] = Math.max(rightProfit[i + 1], maxPrice - prices[i]);
        }

        int combined = 0;
        for (int i = 0; i < n; i++) {
            // Day i can serve as sell day of trade 1 and/or buy day of trade 2 cleanly
            combined = Math.max(combined, leftProfit[i] + rightProfit[i]);
        }
        return combined;
    }

    /**
     * Approach 3: General K=2 Tabulated Transaction DP (`dp[t][day]`).
     * Maintains running `maxDiff = max(dp[t-1][j] - prices[j])` for O(K * N) complexity.
     */
    public int maxProfitTabulated(int[] prices) {
        if (prices == null || prices.length <= 1) return 0;
        int n = prices.length;
        int[][] dp = new int[3][n];

        for (int t = 1; t <= 2; t++) {
            int maxDiff = -prices[0];
            for (int d = 1; d < n; d++) {
                dp[t][d] = Math.max(dp[t][d - 1], prices[d] + maxDiff);
                maxDiff = Math.max(maxDiff, dp[t - 1][d] - prices[d]);
            }
        }
        return dp[2][n - 1];
    }

    /**
     * Helper: Find the optimal split day dividing first and second non-overlapping trades.
     */
    public int findOptimalSplitDay(int[] prices) {
        if (prices == null || prices.length <= 1) return 0;
        int n = prices.length;
        int[] left = new int[n];
        int minP = prices[0];
        for (int i = 1; i < n; i++) {
            minP = Math.min(minP, prices[i]);
            left[i] = Math.max(left[i - 1], prices[i] - minP);
        }
        int[] right = new int[n];
        int maxP = prices[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            maxP = Math.max(maxP, prices[i]);
            right[i] = Math.max(right[i + 1], maxP - prices[i]);
        }
        int bestDay = 0, bestSum = -1;
        for (int i = 0; i < n; i++) {
            if (left[i] + right[i] > bestSum) {
                bestSum = left[i] + right[i];
                bestDay = i;
            }
        }
        return bestDay;
    }

    public static void main(String[] args) {
        StockDP_P2_BuySellStockIII solver = new StockDP_P2_BuySellStockIII();
        int[] prices = {3, 3, 5, 0, 0, 3, 1, 4};
        System.out.println("4-State FSM: " + solver.maxProfit(prices));
        System.out.println("Bidirectional DP: " + solver.maxProfitBidirectional(prices));
        System.out.println("Tabulated K=2: " + solver.maxProfitTabulated(prices));
        System.out.println("Optimal Split Day: " + solver.findOptimalSplitDay(prices));
    }
}
