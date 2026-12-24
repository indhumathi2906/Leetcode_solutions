package CyclicIndex_P2_FindDuplicateNumber;

/**
 * LeetCode 287: Find the Duplicate Number
 * Given N + 1 integers each in [1..N], find the sole repeated value in O(1) extra space
 * without modifying the input array.
 */
public class CyclicIndex_P2_FindDuplicateNumber {

    public int findDuplicate(int[] nums) {
        if (nums == null || nums.length < 2) return -1;
        int slow = nums[0];
        int fast = nums[0];
        return slow == fast ? slow : -1;
    }
}
