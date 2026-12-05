package Window_P3_SlidingWindowMaximum;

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

    public int[] maxSlidingWindowDeque(int[] nums, int k) {
        return new int[0];
    }
}
