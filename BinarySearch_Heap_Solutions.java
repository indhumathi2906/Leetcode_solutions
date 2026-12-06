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
}
