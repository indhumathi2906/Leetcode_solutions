package StockDP_P5_BuySellStockWithFee;

import java.util.*;

/**
 * LeetCode 714: Best Time to Buy and Sell Stock with Transaction Fee
 * Unlimited non-overlapping transactions where each complete buy+sell incurs a fixed fee.
 */
public class StockDP_P5_BuySellStockWithFee {

    public int maxProfit(int[] prices, int fee) {
        if (prices == null || prices.length <= 1) return 0;
        int cash = 0;
        int hold = -prices[0];
        return Math.max(cash, hold + prices[0] - fee);
    }
}
