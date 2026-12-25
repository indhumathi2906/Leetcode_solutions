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
        // At most floor(N / 2) non-overlapping up-swings can ever exist in an N-day array
        if (k >= n / 2) return unlimitedTradesProfit(prices);

        int[] buy = new int[k + 1];
        int[] sell = new int[k + 1];
        Arrays.fill(buy, Integer.MIN_VALUE / 2);

        for (int price : prices) {
            for (int t = 1; t <= k; t++) {
                // Iterating t ascending lets `sell[t-1]` reflect same-day optimal profit for t-1 trades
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

    /**
     * Approach 3: Min-Heap + Stack Valley/Peak Swing Merging (O(N log N) Even for Huge K).
     * Extracts all positive rising swings and repeatedly merges/drops minimum-loss swings until <= k remain.
     */
    public int maxProfitHeapMerge(int k, int[] prices) {
        if (k <= 0 || prices == null || prices.length <= 1) return 0;
        int n = prices.length;
        Deque<int[]> stack = new ArrayDeque<>();
        PriorityQueue<Integer> gains = new PriorityQueue<>();

        int v = 0, p = 0;
        while (p < n) {
            for (v = p; v < n - 1 && prices[v] >= prices[v + 1]; v++);
            for (p = v + 1; p < n && prices[p] >= prices[p - 1]; p++);
            p--;
            if (v >= p) break;

            while (!stack.isEmpty() && prices[v] < prices[stack.peek()[0]]) {
                int[] prev = stack.pop();
                gains.offer(prices[prev[1]] - prices[prev[0]]);
            }
            while (!stack.isEmpty() && prices[p] >= prices[stack.peek()[1]]) {
                int[] prev = stack.pop();
                gains.offer(prices[prev[1]] - prices[v]);
                v = prev[0];
            }
            stack.push(new int[]{v, p});
            p++;
        }
        while (!stack.isEmpty()) {
            int[] rem = stack.pop();
            gains.offer(prices[rem[1]] - prices[rem[0]]);
        }
        while (gains.size() > k) {
            gains.poll();
        }
        int total = 0;
        for (int g : gains) total += g;
        return total;
    }

    /**
     * Helper: Return diminishing marginal profit gained by adding each extra allowed trade 1..k.
     */
    public int[] marginalProfitCurve(int k, int[] prices) {
        int[] curve = new int[k + 1];
        for (int t = 1; t <= k; t++) {
            curve[t] = maxProfit(t, prices);
        }
        return curve;
    }

    public static void main(String[] args) {
        StockDP_P3_BuySellStockIV solver = new StockDP_P3_BuySellStockIV();
        int[] prices = {3, 2, 6, 5, 0, 3};
        System.out.println("Rolling O(K) DP (k=2): " + solver.maxProfit(2, prices));
        System.out.println("2D Table DP (k=2): " + solver.maxProfit2D(2, prices));
        System.out.println("Heap-Merge O(N log N) (k=2): " + solver.maxProfitHeapMerge(2, prices));
        System.out.println("Marginal Curve k=0..3: "
                + Arrays.toString(solver.marginalProfitCurve(3, prices)));
    }
}
