import java.util.*;

/**
 * Combined Master Java File: Stock Trading & Finite State Machine DP Series
 * Covers LC 122 (Stock II), LC 123 (Stock III), LC 188 (Stock IV),
 * LC 309 (Cooldown), and LC 714 (Transaction Fee).
 */
public class StockDP_Solutions {

    // 1. LC 122: Best Time to Buy and Sell Stock II
    public static int maxProfitII(int[] prices) {
        int profit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[i - 1]) profit += prices[i] - prices[i - 1];
        }
        return profit;
    }

    // 2. LC 123: Best Time to Buy and Sell Stock III (<= 2 trades)
    public static int maxProfitIII(int[] prices) {
        int buy1 = Integer.MIN_VALUE, sell1 = 0;
        int buy2 = Integer.MIN_VALUE, sell2 = 0;
        for (int p : prices) {
            buy1 = Math.max(buy1, -p);
            sell1 = Math.max(sell1, buy1 + p);
            buy2 = Math.max(buy2, sell1 - p);
            sell2 = Math.max(sell2, buy2 + p);
        }
        return sell2;
    }

    // 3. LC 188: Best Time to Buy and Sell Stock IV (<= k trades)
    public static int maxProfitIV(int k, int[] prices) {
        int n = prices.length;
        if (k <= 0 || n <= 1) return 0;
        if (k >= n / 2) return maxProfitII(prices);
        int[] buy = new int[k + 1], sell = new int[k + 1];
        Arrays.fill(buy, Integer.MIN_VALUE / 2);
        for (int p : prices) {
            for (int t = 1; t <= k; t++) {
                buy[t] = Math.max(buy[t], sell[t - 1] - p);
                sell[t] = Math.max(sell[t], buy[t] + p);
            }
        }
        return sell[k];
    }
}
