package Window_P3_SlidingWindowMaximum;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * LeetCode 239: Sliding Window Maximum
 *
 * Given an array nums and a sliding window of size k moving from left to right,
 * return the maximum value in each window position.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(K) deque / O(N) block DP
 */
public class Window_P3_SlidingWindowMaximum {

    public int[] maxSlidingWindow(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0) {
            return new int[0];
        }
        if (k == 1) {
            return nums.clone();
        }
        return maxSlidingWindowDeque(nums, k);
    }

    // Approach 1: Maintain indices in strictly decreasing value order; front is always current max
    public int[] maxSlidingWindowDeque(int[] nums, int k) {
        int n = nums.length;
        int[] result = new int[n - k + 1];
        Deque<Integer> deque = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            // Evict front index once it slides outside [i - k + 1, i]
            while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }
            // Discard smaller trailing elements that can never become window max
            while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]) {
                deque.pollLast();
            }
            deque.offerLast(i);
            if (i >= k - 1) {
                result[i - k + 1] = nums[deque.peekFirst()];
            }
        }
        return result;
    }

    // Approach 2: Partition array into k-sized blocks so any window spans at most two blocks
    public int[] maxSlidingWindowBlockDP(int[] nums, int k) {
        int n = nums.length;
        int[] leftMax = new int[n];
        int[] rightMax = new int[n];

        for (int i = 0; i < n; i++) {
            leftMax[i] = (i % k == 0) ? nums[i] : Math.max(leftMax[i - 1], nums[i]);
            int j = n - 1 - i;
            rightMax[j] = (j == n - 1 || (j + 1) % k == 0) ? nums[j] : Math.max(rightMax[j + 1], nums[j]);
        }

        int[] result = new int[n - k + 1];
        for (int i = 0; i <= n - k; i++) {
            result[i] = Math.max(rightMax[i], leftMax[i + k - 1]);
        }
        return result;
    }

    public int[] minSlidingWindowDeque(int[] nums, int k) {
        int n = nums.length;
        int[] result = new int[n - k + 1];
        Deque<Integer> deque = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }
            while (!deque.isEmpty() && nums[deque.peekLast()] >= nums[i]) {
                deque.pollLast();
            }
            deque.offerLast(i);
            if (i >= k - 1) {
                result[i - k + 1] = nums[deque.peekFirst()];
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Window_P3_SlidingWindowMaximum solver = new Window_P3_SlidingWindowMaximum();
        int[] nums = {1, 3, -1, -3, 5, 3, 6, 7};
        System.out.println("Test 1 Deque Max: " + Arrays.toString(solver.maxSlidingWindowDeque(nums, 3)));
        System.out.println("Test 1 Block DP:  " + Arrays.toString(solver.maxSlidingWindowBlockDP(nums, 3)));
        System.out.println("Test 1 Deque Min: " + Arrays.toString(solver.minSlidingWindowDeque(nums, 3)));
        System.out.println("Test 2 k=1:       " + Arrays.toString(solver.maxSlidingWindow(new int[]{4, 2}, 1)));
    }
}
