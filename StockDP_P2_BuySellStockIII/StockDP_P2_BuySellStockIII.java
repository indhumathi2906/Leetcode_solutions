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
            buy2 = Math.max(buy2, sell1 - price);
            sell2 = Math.max(sell2, buy2 + price);
        }
        return sell2;
    }
}
