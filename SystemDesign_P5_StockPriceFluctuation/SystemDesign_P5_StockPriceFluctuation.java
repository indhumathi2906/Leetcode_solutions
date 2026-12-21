package SystemDesign_P5_StockPriceFluctuation;

import java.util.*;

/**
 * LeetCode 2034: Stock Price Fluctuation
 * Handle live timestamped price corrections while supporting current(), maximum(), and minimum().
 */
public class SystemDesign_P5_StockPriceFluctuation {

    private int latestTimestamp = 0;
    private final Map<Integer, Integer> timestampToPrice = new HashMap<>();

    public SystemDesign_P5_StockPriceFluctuation() {
    }

    public void update(int timestamp, int price) {
        latestTimestamp = Math.max(latestTimestamp, timestamp);
        timestampToPrice.put(timestamp, price);
    }

    public int current() {
        return timestampToPrice.getOrDefault(latestTimestamp, 0);
    }

    public int maximum() {
        return 0;
    }

    public int minimum() {
        return 0;
    }
}
