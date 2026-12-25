package StockDP_P5_BuySellStockWithFee;

import java.util.*;

/**
 * LeetCode 714: Best Time to Buy and Sell Stock with Transaction Fee
 * Unlimited non-overlapping transactions where each complete buy+sell incurs a fixed fee.
 */
public class StockDP_P5_BuySellStockWithFee {

    /**
     * Approach 1: O(1)-Space `cash` vs `hold` Finite State Machine DP.
     * Deducts `fee` once upon each sell transition without integer overflow risk.
     * Time Complexity: O(N), Space Complexity: O(1).
     */
    public int maxProfit(int[] prices, int fee) {
        if (prices == null || prices.length <= 1) return 0;
        int cash = 0;
        int hold = -prices[0];

        for (int i = 1; i < prices.length; i++) {
            int prevCash = cash;
            cash = Math.max(cash, hold + prices[i] - fee);
            hold = Math.max(hold, prevCash - prices[i]);
        }
        return cash;
    }

    /**
     * Approach 2: Greedy Effective-Buy Hysteresis Tracker.
     * Maintains `effectiveBuy = price + fee` so dipping at least `fee` resets cost basis cleanly.
     * Time Complexity: O(N), Space Complexity: O(1).
     */
    public int maxProfitGreedyHysteresis(int[] prices, int fee) {
        if (prices == null || prices.length <= 1) return 0;
        int effectiveBuy = prices[0] + fee;
        int profit = 0;

        for (int i = 1; i < prices.length; i++) {
            if (prices[i] + fee < effectiveBuy) {
                effectiveBuy = prices[i] + fee;
            } else if (prices[i] > effectiveBuy) {
                profit += prices[i] - effectiveBuy;
                // Setting effectiveBuy = prices[i] (without +fee) lets rising climbs extend fee-free
                effectiveBuy = prices[i];
            }
        }
        return profit;
    }

    /**
     * Approach 3: Track Both Maximum Profit AND Minimum Transaction Count Realizing It.
     */
    public int[] maxProfitAndMinTrades(int[] prices, int fee) {
        if (prices == null || prices.length <= 1) return new int[]{0, 0};
        int cash = 0, cashTrades = 0;
        int hold = -prices[0], holdTrades = 0;

        for (int i = 1; i < prices.length; i++) {
            // Tie-breaking prefers equal maximum profit with fewer fee-paying round trips
            int sellVal = hold + prices[i] - fee;
            int nextCash = cash, nextCashTrades = cashTrades;
            if (sellVal > cash || (sellVal == cash && holdTrades + 1 < cashTrades)) {
                nextCash = sellVal;
                nextCashTrades = holdTrades + 1;
            }

            int buyVal = cash - prices[i];
            int nextHold = hold, nextHoldTrades = holdTrades;
            if (buyVal > hold || (buyVal == hold && cashTrades < holdTrades)) {
                nextHold = buyVal;
                nextHoldTrades = cashTrades;
            }
            cash = nextCash;
            cashTrades = nextCashTrades;
            hold = nextHold;
            holdTrades = nextHoldTrades;
        }
        return new int[]{cash, cashTrades};
    }

    /**
     * Helper: Compute total commission fees paid across the minimum-trade optimal plan.
     */
    public int totalFeesPaid(int[] prices, int fee) {
        int[] stats = maxProfitAndMinTrades(prices, fee);
        return stats[1] * fee;
    }

    public static void main(String[] args) {
        StockDP_P5_BuySellStockWithFee solver = new StockDP_P5_BuySellStockWithFee();
        int[] prices = {1, 3, 2, 8, 4, 9};
        int fee = 2;
        int[] stats = solver.maxProfitAndMinTrades(prices, fee);
        System.out.println("State DP Profit: " + solver.maxProfit(prices, fee));
        System.out.println("Greedy Hysteresis Profit: "
                + solver.maxProfitGreedyHysteresis(prices, fee));
        System.out.println("Optimal Profit=" + stats[0] + ", MinTrades=" + stats[1]
                + ", FeesPaid=" + solver.totalFeesPaid(prices, fee));
    }
}
