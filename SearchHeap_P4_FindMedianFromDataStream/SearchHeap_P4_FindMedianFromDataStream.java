package SearchHeap_P4_FindMedianFromDataStream;

import java.util.Collections;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.TreeMap;

/**
 * LeetCode 295: Find Median from Data Stream
 *
 * Design a data structure supporting addNum(int num) and findMedian() in O(log N)
 * and O(1) time respectively using balanced Max-Heap and Min-Heap halves.
 *
 * Time Complexity: addNum O(log N), findMedian O(1)
 * Space Complexity: O(N)
 */
public class SearchHeap_P4_FindMedianFromDataStream {

    // Approach 1: Maintain lowerMaxHeap.size() == upperMinHeap.size() or +1, and max(lower) <= min(upper)
    public static class MedianFinder {
        private final PriorityQueue<Integer> lowerMaxHeap;
        private final PriorityQueue<Integer> upperMinHeap;

        public MedianFinder() {
            lowerMaxHeap = new PriorityQueue<>(Collections.reverseOrder());
            upperMinHeap = new PriorityQueue<>();
        }

        public void addNum(int num) {
            // Route through lowerMaxHeap then upperMinHeap to preserve ordering invariant
            lowerMaxHeap.offer(num);
            upperMinHeap.offer(lowerMaxHeap.poll());
            if (lowerMaxHeap.size() < upperMinHeap.size()) {
                lowerMaxHeap.offer(upperMinHeap.poll());
            }
        }

        public double findMedian() {
            if (lowerMaxHeap.isEmpty()) return 0.0;
            if (lowerMaxHeap.size() > upperMinHeap.size()) {
                return lowerMaxHeap.peek();
            }
            return (lowerMaxHeap.peek() + upperMinHeap.peek()) / 2.0;
        }

        public int size() {
            return lowerMaxHeap.size() + upperMinHeap.size();
        }

        public void clear() {
            lowerMaxHeap.clear();
            upperMinHeap.clear();
        }
    }

    // Approach 2: Ordered frequency map optimizes memory when stream values have many duplicates
    public static class FrequencyMedianFinder {
        private final TreeMap<Integer, Integer> counts = new TreeMap<>();
        private int total = 0;

        public void addNum(int num) {
            counts.put(num, counts.getOrDefault(num, 0) + 1);
            total++;
        }

        public double findMedian() {
            if (total == 0) return 0.0;
            int leftTarget = (total + 1) / 2;
            int rightTarget = (total + 2) / 2;
            int seen = 0;
            int leftVal = 0, rightVal = 0;
            for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
                int prevSeen = seen;
                seen += entry.getValue();
                if (prevSeen < leftTarget && seen >= leftTarget) leftVal = entry.getKey();
                if (prevSeen < rightTarget && seen >= rightTarget) {
                    rightVal = entry.getKey();
                    break;
                }
            }
            return (leftVal + rightVal) / 2.0;
        }
    }

    public static void main(String[] args) {
        MedianFinder finder = new MedianFinder();
        FrequencyMedianFinder freqFinder = new FrequencyMedianFinder();
        int[] stream = {5, 15, 1, 3, 2, 8};

        for (int num : stream) {
            finder.addNum(num);
            freqFinder.addNum(num);
            System.out.println("Added " + num + " -> DualHeap: " + finder.findMedian()
                    + ", TreeMap: " + freqFinder.findMedian());
        }
        System.out.println("Stream Size: " + finder.size());
        finder.clear();
        System.out.println("After Clear: " + finder.findMedian());
    }
}
