package SearchHeap_P4_FindMedianFromDataStream;

import java.util.Collections;
import java.util.PriorityQueue;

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

    public static class MedianFinder {
        private final PriorityQueue<Integer> lowerMaxHeap;
        private final PriorityQueue<Integer> upperMinHeap;

        public MedianFinder() {
            lowerMaxHeap = new PriorityQueue<>(Collections.reverseOrder());
            upperMinHeap = new PriorityQueue<>();
        }

        public void addNum(int num) {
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
    }
}
