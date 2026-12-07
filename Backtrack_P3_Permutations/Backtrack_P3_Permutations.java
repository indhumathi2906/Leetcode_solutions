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

    // Approach 1: Preserve input order by scanning unused elements at each slot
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

    // Approach 2: Partition array into fixed prefix [0..start-1] and candidate suffix [start..n-1]
    public List<List<Integer>> permuteSwap(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        int[] arr = nums.clone();
        backtrackSwap(arr, 0, result);
        return result;
    }

    private void backtrackSwap(int[] arr, int start, List<List<Integer>> result) {
        if (start == arr.length) {
            List<Integer> perm = new ArrayList<>(arr.length);
            for (int num : arr) perm.add(num);
            result.add(perm);
            return;
        }
        for (int i = start; i < arr.length; i++) {
            swap(arr, start, i);
            backtrackSwap(arr, start + 1, result);
            swap(arr, start, i); // Restore original order before trying next candidate
        }
    }

    private void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }

    // Approach 3: Insert each new element into every possible gap of prior permutations
    public List<List<Integer>> permuteIterative(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        result.add(new ArrayList<>());
        for (int num : nums) {
            List<List<Integer>> nextLevel = new ArrayList<>();
            for (List<Integer> perm : result) {
                for (int pos = 0; pos <= perm.size(); pos++) {
                    List<Integer> copy = new ArrayList<>(perm);
                    copy.add(pos, num);
                    nextLevel.add(copy);
                }
            }
            result = nextLevel;
        }
        return result;
    }

    public static void main(String[] args) {
        Backtrack_P3_Permutations solver = new Backtrack_P3_Permutations();
        int[] nums1 = {1, 2, 3};
        int[] nums2 = {0, 1};
        System.out.println("Test 1 Used-Array: " + solver.permuteUsedArray(nums1));
        System.out.println("Test 1 In-Place:   " + solver.permuteSwap(nums1));
        System.out.println("Test 1 Iterative:  " + solver.permuteIterative(nums1));
        System.out.println("Test 2 Pair:       " + solver.permute(nums2));
    }
}
