package CyclicIndex_P2_FindDuplicateNumber;

/**
 * LeetCode 287: Find the Duplicate Number
 * Given N + 1 integers each in [1..N], find the sole repeated value in O(1) extra space
 * without modifying the input array.
 */
public class CyclicIndex_P2_FindDuplicateNumber {

    /**
     * Approach 1: Floyd's Cycle Detection on Functional Graph i -> nums[i].
     * Duplicate target has in-degree >= 2, making it the cycle entry point from index 0.
     * Time Complexity: O(N), Space Complexity: O(1), Read-Only Input.
     */
    public int findDuplicate(int[] nums) {
        if (nums == null || nums.length < 2) return -1;
        int slow = nums[0];
        int fast = nums[0];

        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);

        slow = nums[0];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow;
    }
}
