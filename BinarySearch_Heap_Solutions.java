import java.util.Collections;
import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * Combined Master File: Binary Search & Heap Series (5 Classic Problems)
 * Covers LC 33, LC 4, LC 215, LC 295, and LC 23.
 */
public class BinarySearch_Heap_Solutions {

    // 1. LeetCode 33: Search in Rotated Sorted Array
    public static int searchRotated(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) return mid;
            if (nums[left] <= nums[mid]) {
                if (target >= nums[left] && target < nums[mid]) right = mid - 1;
                else left = mid + 1;
            } else {
                if (target > nums[mid] && target <= nums[right]) left = mid + 1;
                else right = mid - 1;
            }
        }
        return -1;
    }

    // 2. LeetCode 4: Median of Two Sorted Arrays
    public static double findMedianSortedArrays(int[] a, int[] b) {
        if (a.length > b.length) return findMedianSortedArrays(b, a);
        int m = a.length, n = b.length, left = 0, right = m;
        while (left <= right) {
            int i = left + (right - left) / 2;
            int j = (m + n + 1) / 2 - i;
            int la = (i == 0) ? Integer.MIN_VALUE : a[i - 1];
            int ra = (i == m) ? Integer.MAX_VALUE : a[i];
            int lb = (j == 0) ? Integer.MIN_VALUE : b[j - 1];
            int rb = (j == n) ? Integer.MAX_VALUE : b[j];
            if (la <= rb && lb <= ra) {
                return (m + n) % 2 == 0 ? (Math.max(la, lb) + Math.min(ra, rb)) / 2.0 : Math.max(la, lb);
            } else if (la > rb) right = i - 1;
            else left = i + 1;
        }
        return 0.0;
    }

    // 3. LeetCode 215: Kth Largest Element in an Array
    public static int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int n : nums) {
            pq.offer(n);
            if (pq.size() > k) pq.poll();
        }
        return pq.peek();
    }

    // 4. LeetCode 295: Find Median from Data Stream
    public static class MedianFinder {
        private final PriorityQueue<Integer> low = new PriorityQueue<>(Collections.reverseOrder());
        private final PriorityQueue<Integer> high = new PriorityQueue<>();

        public void addNum(int num) {
            low.offer(num);
            high.offer(low.poll());
            if (low.size() < high.size()) low.offer(high.poll());
        }

        public double findMedian() {
            return low.size() > high.size() ? low.peek() : (low.peek() + high.peek()) / 2.0;
        }
    }

    // 5. LeetCode 23: Merge k Sorted Lists
    public static class ListNode {
        public int val;
        public ListNode next;
        public ListNode(int val) { this.val = val; }
    }

    public static ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a.val));
        for (ListNode node : lists) {
            if (node != null) pq.offer(node);
        }
        ListNode dummy = new ListNode(0), tail = dummy;
        while (!pq.isEmpty()) {
            ListNode curr = pq.poll();
            tail.next = curr;
            tail = tail.next;
            if (curr.next != null) pq.offer(curr.next);
        }
        return dummy.next;
    }

    public static void main(String[] args) {
        System.out.println("P1 Rotated Search: " + searchRotated(new int[]{4,5,6,7,0,1,2}, 0));
        System.out.println("P2 Median Arrays:  " + findMedianSortedArrays(new int[]{1,3}, new int[]{2}));
        System.out.println("P3 Kth Largest:    " + findKthLargest(new int[]{3,2,1,5,6,4}, 2));
        MedianFinder mf = new MedianFinder();
        mf.addNum(1); mf.addNum(2); mf.addNum(3);
        System.out.println("P4 Stream Median:  " + mf.findMedian());
        ListNode a = new ListNode(1); a.next = new ListNode(4);
        ListNode b = new ListNode(2); b.next = new ListNode(3);
        System.out.println("P5 Merge K Head:   " + mergeKLists(new ListNode[]{a, b}).val);
    }
}
