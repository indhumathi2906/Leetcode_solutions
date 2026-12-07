package Backtrack_P3_Permutations;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 46: Permutations
 *
 * Given an array nums of distinct integers, return all possible permutations in any order.
 *
 * Time Complexity: O(N * N!)
 * Space Complexity: O(N) auxiliary recursion stack
 */
public class Backtrack_P3_Permutations {

    public List<List<Integer>> permute(int[] nums) {
        if (nums == null || nums.length == 0) {
            return new ArrayList<>();
        }
        return permuteUsedArray(nums);
    }

    public List<List<Integer>> permuteUsedArray(int[] nums) {
        return new ArrayList<>();
    }
}
