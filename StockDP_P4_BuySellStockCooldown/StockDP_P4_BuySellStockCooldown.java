package StockDP_P4_BuySellStockCooldown;

import java.util.*;

/**
 * LeetCode 309: Best Time to Buy and Sell Stock with Cooldown
 * Unlimited transactions, except after selling you must wait at least 1 cooldown day
 * before buying again.
 */
public class StockDP_P4_BuySellStockCooldown {

    /**
     * Approach 1: 3-State Finite State Machine (`hold`, `sold`, `rest`).
     * `sold` = sold today (enters cooldown); `rest` = cash without selling today.
     * Time Complexity: O(N), Space Complexity: O(1).
     */
    public int maxProfit(int[] prices) {
        if (prices == null || prices.length <= 1) return 0;
        int hold = -prices[0];
        int sold = 0;
        int rest = 0;

        for (int i = 1; i < prices.length; i++) {
            int prevSold = sold;
            sold = hold + prices[i];
            hold = Math.max(hold, rest - prices[i]);
            rest = Math.max(rest, prevSold);
        }
        return Math.max(sold, rest);
    }
}
