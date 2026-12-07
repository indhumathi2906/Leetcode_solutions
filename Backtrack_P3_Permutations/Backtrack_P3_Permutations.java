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
        List<List<Integer>> result = new ArrayList<>();
        backtrackUsed(nums, new boolean[nums.length], new ArrayList<>(), result);
        return result;
    }

    private void backtrackUsed(int[] nums, boolean[] used, List<Integer> current, List<List<Integer>> result) {
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;
            used[i] = true;
            current.add(nums[i]);
            backtrackUsed(nums, used, current, result);
            current.remove(current.size() - 1);
            used[i] = false;
        }
    }
}
