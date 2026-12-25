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

    public int maxProfit(int k, int[] prices) {
        if (k <= 0 || prices == null || prices.length <= 1) return 0;
        if (k >= prices.length / 2) return unlimitedTradesProfit(prices);
        return 0;
    }
}
