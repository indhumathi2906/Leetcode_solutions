package Backtrack_P2_CombinationSum;

import java.util.ArrayList;
import java.util.Arrays;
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

    // Approach 1: Sort candidates so loop can break early once nums[i] exceeds remaining sum
    public List<List<Integer>> combinationSumSorted(int[] candidates, int target) {
        int[] sorted = candidates.clone();
        Arrays.sort(sorted);
        List<List<Integer>> result = new ArrayList<>();
        backtrack(sorted, 0, target, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] nums, int start, int remaining, List<Integer> current, List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = start; i < nums.length; i++) {
            if (nums[i] > remaining) break; // Prune all larger candidates
            current.add(nums[i]);
            // Pass i (not i + 1) because each candidate may be reused unlimited times
            backtrack(nums, i, remaining - nums[i], current, result);
            current.remove(current.size() - 1);
        }
    }

    // Approach 2: Binary choice per candidate index (reuse current vs advance to idx + 1)
    public List<List<Integer>> combinationSumIncludeExclude(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        includeExclude(candidates, 0, target, new ArrayList<>(), result);
        return result;
    }

    private void includeExclude(int[] nums, int idx, int remaining, List<Integer> current, List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(current));
            return;
        }
        if (idx == nums.length || remaining < 0) return;

        current.add(nums[idx]);
        includeExclude(nums, idx, remaining - nums[idx], current, result);
        current.remove(current.size() - 1);

        includeExclude(nums, idx + 1, remaining, current, result);
    }

    public int countCombinations(int[] candidates, int target) {
        int[] dp = new int[target + 1];
        dp[0] = 1;
        for (int coin : candidates) {
            for (int sum = coin; sum <= target; sum++) {
                dp[sum] += dp[sum - coin];
            }
        }
        return dp[target];
    }

    public static void main(String[] args) {
        Backtrack_P2_CombinationSum solver = new Backtrack_P2_CombinationSum();
        int[] candidates1 = {2, 3, 6, 7};
        int[] candidates2 = {2, 3, 5};
        System.out.println("Test 1 Sorted (7):   " + solver.combinationSumSorted(candidates1, 7));
        System.out.println("Test 1 Inc/Exc (7):  " + solver.combinationSumIncludeExclude(candidates1, 7));
        System.out.println("Test 1 Count DP (7): " + solver.countCombinations(candidates1, 7));
        System.out.println("Test 2 Sorted (8):   " + solver.combinationSum(candidates2, 8));
    }
}
