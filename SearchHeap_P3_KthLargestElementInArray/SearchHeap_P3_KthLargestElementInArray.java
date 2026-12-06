package SearchHeap_P3_KthLargestElementInArray;

import java.util.PriorityQueue;
import java.util.Random;

/**
 * LeetCode 215: Kth Largest Element in an Array
 *
 * Given an integer array nums and an integer k, return the kth largest element
 * in the array without sorting the entire input.
 *
 * Time Complexity: O(N log K) heap / O(N) average Quickselect
 * Space Complexity: O(K) heap / O(1) Quickselect
 */
public class SearchHeap_P3_KthLargestElementInArray {

    private static final Random RANDOM = new Random(42);

    public int findKthLargest(int[] nums, int k) {
        if (nums == null || k <= 0 || k > nums.length) {
            throw new IllegalArgumentException("Invalid array or k");
        }
        return findKthLargestMinHeap(nums, k);
    }

    // Approach 1: Maintain the k largest elements seen so far; root is the kth largest
    public int findKthLargestMinHeap(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        return minHeap.peek();
    }

    // Approach 2: Three-way partition prevents quadratic degradation when duplicates dominate
    public int findKthLargestQuickselect(int[] nums, int k) {
        int[] copy = nums.clone();
        int targetIdx = copy.length - k;
        int left = 0, right = copy.length - 1;

        while (left <= right) {
            int pivot = copy[left + RANDOM.nextInt(right - left + 1)];
            int lt = left, i = left, gt = right;
            while (i <= gt) {
                if (copy[i] < pivot) {
                    swap(copy, lt++, i++);
                } else if (copy[i] > pivot) {
                    swap(copy, i, gt--);
                } else {
                    i++;
                }
            }
            if (targetIdx < lt) right = lt - 1;
            else if (targetIdx > gt) left = gt + 1;
            else return copy[targetIdx];
        }
        return -1;
    }

    private void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }

    // Approach 3: Value-bucket frequency scan in linear time for bounded integer ranges
    public int findKthLargestCounting(int[] nums, int k) {
        int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
        for (int num : nums) {
            min = Math.min(min, num);
            max = Math.max(max, num);
        }
        int[] count = new int[max - min + 1];
        for (int num : nums) {
            count[num - min]++;
        }
        int remaining = k;
        for (int i = count.length - 1; i >= 0; i--) {
            remaining -= count[i];
            if (remaining <= 0) {
                return i + min;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        SearchHeap_P3_KthLargestElementInArray solver = new SearchHeap_P3_KthLargestElementInArray();
        int[] nums1 = {3, 2, 1, 5, 6, 4};
        int[] nums2 = {3, 2, 3, 1, 2, 4, 5, 5, 6};
        System.out.println("Test 1 MinHeap (2nd):     " + solver.findKthLargestMinHeap(nums1, 2));
        System.out.println("Test 2 Quickselect (4th): " + solver.findKthLargestQuickselect(nums2, 4));
        System.out.println("Test 2 Counting (4th):    " + solver.findKthLargestCounting(nums2, 4));
    }
}
