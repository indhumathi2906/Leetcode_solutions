package Backtrack_P2_CombinationSum;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 39: Combination Sum
 *
 * Given an array of distinct integers candidates and a target integer,
 * return all unique combinations of candidates where the chosen numbers sum to target.
 *
 * Time Complexity: O(N^(T/M + 1)) worst-case search tree
 * Space Complexity: O(T/M) recursion depth
 */
public class Backtrack_P2_CombinationSum {

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        if (candidates == null || candidates.length == 0 || target <= 0) {
            return new ArrayList<>();
        }
        return combinationSumSorted(candidates, target);
    }

    public List<List<Integer>> combinationSumSorted(int[] candidates, int target) {
        return new ArrayList<>();
    }
}
