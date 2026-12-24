package CyclicIndex_P3_FindAllDuplicates;

import java.util.*;

/**
 * LeetCode 442: Find All Duplicates in an Array
 * Given array of integers in [1..N] where elements appear once or twice,
 * return all elements appearing twice in O(N) time and O(1) extra space.
 */
public class CyclicIndex_P3_FindAllDuplicates {

    /**
     * Approach 1: In-Place Sign Flipping Using Input Array as Visited Bitset.
     * Visiting `val` negates `nums[val - 1]`; if already negative, `val` appeared twice.
     * Time Complexity: O(N), Space Complexity: O(1) extra.
     */
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> duplicates = new ArrayList<>();
        if (nums == null || nums.length < 2) return duplicates;

        for (int i = 0; i < nums.length; i++) {
            int val = Math.abs(nums[i]);
            int slot = val - 1;
            if (nums[slot] < 0) {
                duplicates.add(val);
            } else {
                nums[slot] = -nums[slot];
            }
        }
        return duplicates;
    }
}
