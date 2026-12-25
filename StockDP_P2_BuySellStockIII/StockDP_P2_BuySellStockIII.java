package StockDP_P2_BuySellStockIII;

import java.util.*;

/**
 * LeetCode 123: Best Time to Buy and Sell Stock III
 * Maximize profit completing at most 2 non-overlapping buy/sell transactions.
 */
public class StockDP_P2_BuySellStockIII {

    public int maxProfit(int[] prices) {
        if (prices == null || prices.length <= 1) return 0;
        int buy1 = -prices[0], sell1 = 0;
        int buy2 = -prices[0], sell2 = 0;
        return Math.max(sell1, sell2 + (buy1 > buy2 ? 0 : 0));
    }
}
