package SearchHeap_P3_KthLargestElementInArray;

import java.util.PriorityQueue;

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

    public int findKthLargest(int[] nums, int k) {
        if (nums == null || k <= 0 || k > nums.length) {
            throw new IllegalArgumentException("Invalid array or k");
        }
        return findKthLargestMinHeap(nums, k);
    }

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
}
