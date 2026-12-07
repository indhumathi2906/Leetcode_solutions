package Backtrack_P1_Subsets;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 78: Subsets
 *
 * Given an integer array nums of unique elements, return all possible subsets (the power set).
 * The solution set must not contain duplicate subsets.
 *
 * Time Complexity: O(N * 2^N)
 * Space Complexity: O(N) recursion / O(N * 2^N) output
 */
public class Backtrack_P1_Subsets {

    public List<List<Integer>> subsets(int[] nums) {
        if (nums == null || nums.length == 0) {
            List<List<Integer>> empty = new ArrayList<>();
            empty.add(new ArrayList<>());
            return empty;
        }
        return subsetsBacktrack(nums);
    }

    // Approach 1: Every node in the recursion tree represents a valid unique subset
    public List<List<Integer>> subsetsBacktrack(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] nums, int start, List<Integer> current, List<List<Integer>> result) {
        result.add(new ArrayList<>(current));
        for (int i = start; i < nums.length; i++) {
            current.add(nums[i]);
            backtrack(nums, i + 1, current, result);
            current.remove(current.size() - 1); // Undo choice before exploring next branch
        }
    }

    // Approach 2: Double existing subsets per element without recursion
    public List<List<Integer>> subsetsIterative(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        result.add(new ArrayList<>());
        for (int num : nums) {
            int size = result.size();
            for (int i = 0; i < size; i++) {
                List<Integer> next = new ArrayList<>(result.get(i));
                next.add(num);
                result.add(next);
            }
        }
        return result;
    }

    // Approach 3: Map integers [0, 2^N - 1] bit-by-bit to subset membership
    public List<List<Integer>> subsetsBitmask(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        int total = 1 << nums.length;
        for (int mask = 0; mask < total; mask++) {
            List<Integer> subset = new ArrayList<>();
            for (int i = 0; i < nums.length; i++) {
                if ((mask & (1 << i)) != 0) {
                    subset.add(nums[i]);
                }
            }
            result.add(subset);
        }
        return result;
    }

    public static void main(String[] args) {
        Backtrack_P1_Subsets solver = new Backtrack_P1_Subsets();
        int[] nums = {1, 2, 3};
        System.out.println("Test 1 Backtrack: " + solver.subsetsBacktrack(nums));
        System.out.println("Test 1 Iterative: " + solver.subsetsIterative(nums));
        System.out.println("Test 1 Bitmask:   " + solver.subsetsBitmask(nums));
        System.out.println("Test 2 Empty:     " + solver.subsets(new int[0]));
    }
}
