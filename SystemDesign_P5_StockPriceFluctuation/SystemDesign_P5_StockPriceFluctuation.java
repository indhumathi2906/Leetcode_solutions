package SystemDesign_P5_StockPriceFluctuation;

import java.util.*;

/**
 * LeetCode 2034: Stock Price Fluctuation
 * Handle live timestamped price corrections while supporting current(), maximum(), and minimum().
 */
public class SystemDesign_P5_StockPriceFluctuation {

    private int latestTimestamp = 0;
    private final Map<Integer, Integer> timestampToPrice = new HashMap<>();
    private final PriorityQueue<int[]> maxHeap =
            new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
    private final PriorityQueue<int[]> minHeap =
            new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

    public SystemDesign_P5_StockPriceFluctuation() {
    }

    /**
     * Approach 1: HashMap + Dual Lazy-Deletion Heaps.
     * Evicts stale {price, timestamp} heap entries lazily upon maximum()/minimum() queries.
     * Time: update O(log N), current O(1), max/min amortized O(log N).
     */
    public void update(int timestamp, int price) {
        latestTimestamp = Math.max(latestTimestamp, timestamp);
        timestampToPrice.put(timestamp, price);
        int[] record = new int[]{price, timestamp};
        maxHeap.offer(record);
        minHeap.offer(record);
    }

    public int current() {
        return timestampToPrice.get(latestTimestamp);
    }

    public int maximum() {
        while (!maxHeap.isEmpty()) {
            int[] top = maxHeap.peek();
            // Valid entry matches latest recorded price for its timestamp; stale corrections are discarded
            if (timestampToPrice.get(top[1]) == top[0]) {
                return top[0];
            }
            maxHeap.poll();
        }
        return -1;
    }

    public int minimum() {
        while (!minHeap.isEmpty()) {
            int[] top = minHeap.peek();
            if (timestampToPrice.get(top[1]) == top[0]) {
                return top[0];
            }
            minHeap.poll();
        }
        return -1;
    }

    /**
     * Approach 2: HashMap + Ordered Frequency TreeMap Variant (Eager O(log N) Delete).
     * Prevents unbounded stale entries from accumulating under heavy update workloads.
     */
    public static class TreeMapStockTracker {
        private int latestTime = 0;
        private final Map<Integer, Integer> timePrice = new HashMap<>();
        private final TreeMap<Integer, Integer> priceFreq = new TreeMap<>();

        public void update(int timestamp, int price) {
            latestTime = Math.max(latestTime, timestamp);
            Integer oldPrice = timePrice.put(timestamp, price);
            if (oldPrice != null) {
                int cnt = priceFreq.get(oldPrice);
                // Eagerly prune zero-frequency prices so firstKey()/lastKey() stay O(log N) tight
                if (cnt == 1) priceFreq.remove(oldPrice);
                else priceFreq.put(oldPrice, cnt - 1);
            }
            priceFreq.merge(price, 1, Integer::sum);
        }

        public int current() {
            return timePrice.get(latestTime);
        }

        public int maximum() {
            return priceFreq.lastKey();
        }

        public int minimum() {
            return priceFreq.firstKey();
        }
    }

    /**
     * Helper: Compute current max - min price volatility spread.
     */
    public int priceSpread() {
        if (timestampToPrice.isEmpty()) return 0;
        return maximum() - minimum();
    }

    /**
     * Helper: Count total active unique timestamps tracked in the feed.
     */
    public int activeTimestampsCount() {
        return timestampToPrice.size();
    }

    public static void main(String[] args) {
        SystemDesign_P5_StockPriceFluctuation stock = new SystemDesign_P5_StockPriceFluctuation();
        TreeMapStockTracker treeStock = new TreeMapStockTracker();
        stock.update(1, 10);
        stock.update(2, 5);
        treeStock.update(1, 10);
        treeStock.update(2, 5);
        System.out.println("current=" + stock.current() + ", max=" + stock.maximum());
        stock.update(1, 3);
        treeStock.update(1, 3);
        System.out.println("Corrected max (Heap/TreeMap): "
                + stock.maximum() + " / " + treeStock.maximum());
        System.out.println("min=" + stock.minimum() + ", spread=" + stock.priceSpread()
                + ", timestamps=" + stock.activeTimestampsCount());
    }
}
