package StockDP_P1_BuySellStockII;

import java.util.*;

/**
 * LeetCode 122: Best Time to Buy and Sell Stock II
 * Maximize profit with unlimited sequential buy/sell transactions
 * (holding at most one share at any time).
 */
public class StockDP_P1_BuySellStockII {

    /**
     * Approach 1: Greedy Adjacent Positive Slope Capture.
     * Any multi-day uphill segment decomposes cleanly into unit-day positive increments.
     * Time Complexity: O(N), Space Complexity: O(1).
     */
    public int maxProfit(int[] prices) {
        if (prices == null || prices.length <= 1) return 0;
        int profit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[i - 1]) {
                // Telescoping sum property: (p[b]-p[a]) equals sum of adjacent upward steps
                profit += prices[i] - prices[i - 1];
            }
        }
        return profit;
    }

    /**
     * Approach 2: Finite State Machine DP (`cash` vs `hold`).
     * Generalizes directly to fees, cooldowns, and short-selling constraints.
     * Time Complexity: O(N), Space Complexity: O(1).
     */
    public int maxProfitStateDP(int[] prices) {
        if (prices == null || prices.length <= 1) return 0;
        int cash = 0;
        int hold = -prices[0];

        for (int i = 1; i < prices.length; i++) {
            int nextCash = Math.max(cash, hold + prices[i]);
            // Transition allows selling and buying on the same day without violating single-share cap
            int nextHold = Math.max(hold, cash - prices[i]);
            cash = nextCash;
            hold = nextHold;
        }
        return cash;
    }

    /**
     * Approach 3: Explicit Peak-Valley Swing Matcher.
     * Captures exact minimum valleys and maximum peaks for fewer executed trades.
     */
    public int maxProfitPeakValley(int[] prices) {
        if (prices == null || prices.length <= 1) return 0;
        int i = 0;
        int n = prices.length;
        int profit = 0;

        while (i < n - 1) {
            while (i < n - 1 && prices[i] >= prices[i + 1]) i++;
            int valley = prices[i];
            while (i < n - 1 && prices[i] <= prices[i + 1]) i++;
            int peak = prices[i];
            profit += peak - valley;
        }
        return profit;
    }

    /**
     * Helper: Extract minimal list of (buyDay, sellDay) swing pairs realizing maximum profit.
     */
    public List<int[]> extractOptimalSwings(int[] prices) {
        List<int[]> trades = new ArrayList<>();
        if (prices == null || prices.length <= 1) return trades;
        int i = 0, n = prices.length;
        while (i < n - 1) {
            while (i < n - 1 && prices[i] >= prices[i + 1]) i++;
            int buyDay = i;
            while (i < n - 1 && prices[i] <= prices[i + 1]) i++;
            int sellDay = i;
            if (sellDay > buyDay) {
                trades.add(new int[]{buyDay, sellDay});
            }
        }
        return trades;
    }

    public static void main(String[] args) {
        StockDP_P1_BuySellStockII solver = new StockDP_P1_BuySellStockII();
        int[] prices = {7, 1, 5, 3, 6, 4};
        System.out.println("Greedy Positive Slopes: " + solver.maxProfit(prices));
        System.out.println("State Machine DP: " + solver.maxProfitStateDP(prices));
        System.out.println("Peak-Valley Swings: " + solver.maxProfitPeakValley(prices));
        for (int[] t : solver.extractOptimalSwings(prices)) {
            System.out.println("Trade day " + t[0] + " -> day " + t[1]);
        }
    }
}
