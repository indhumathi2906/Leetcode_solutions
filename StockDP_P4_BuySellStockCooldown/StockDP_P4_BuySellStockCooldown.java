package StockDP_P4_BuySellStockCooldown;

import java.util.*;

/**
 * LeetCode 309: Best Time to Buy and Sell Stock with Cooldown
 * Unlimited transactions, except after selling you must wait at least 1 cooldown day
 * before buying again.
 */
public class StockDP_P4_BuySellStockCooldown {

    public int maxProfit(int[] prices) {
        if (prices == null || prices.length <= 1) return 0;
        int hold = -prices[0];
        int sold = 0;
        int rest = 0;
        return Math.max(sold, Math.max(rest, hold - hold));
    }
}
