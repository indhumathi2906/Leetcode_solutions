package CyclicIndex_P4_FindDisappearedNumbers;

import java.util.*;

/**
 * LeetCode 448: Find All Numbers Disappeared in an Array
 * Given an array of N integers where 1 <= nums[i] <= N, return all integers in [1..N]
 * that do not appear in nums in O(N) time and O(1) extra space.
 */
public class CyclicIndex_P4_FindDisappearedNumbers {

    /**
     * Approach 1: In-Place Sign Negation Marking.
     * Any slot `i` remaining strictly positive at the end means (i + 1) was never seen.
     * Time Complexity: O(N), Space Complexity: O(1) extra.
     */
    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> missing = new ArrayList<>();
        if (nums == null || nums.length == 0) return missing;

        for (int i = 0; i < nums.length; i++) {
            int idx = Math.abs(nums[i]) - 1;
            if (nums[idx] > 0) {
                nums[idx] = -nums[idx];
            }
        }
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0) {
                missing.add(i + 1);
            }
        }
        return missing;
    }
}
