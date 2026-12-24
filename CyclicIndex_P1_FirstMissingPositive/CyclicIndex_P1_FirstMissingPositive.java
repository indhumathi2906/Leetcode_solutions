package CyclicIndex_P1_FirstMissingPositive;

import java.util.*;

/**
 * LeetCode 41: First Missing Positive
 * Find the smallest positive integer (> 0) absent from an unsorted array in O(N) time and O(1) extra space.
 */
public class CyclicIndex_P1_FirstMissingPositive {

    private void swap(int[] nums, int i, int j) {
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }

    /**
     * Approach 1: In-Place Cyclic Sort (Places value v in [1..N] at index v - 1).
     * Each swap places at least one element into its final home -> O(N) total swaps.
     * Time Complexity: O(N), Space Complexity: O(1).
     */
    public int firstMissingPositive(int[] nums) {
        if (nums == null || nums.length == 0) return 1;
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            // Guard nums[nums[i]-1] != nums[i] prevents infinite swaps on duplicate positives
            while (nums[i] >= 1 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                swap(nums, i, nums[i] - 1);
            }
        }
        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }
        return n + 1;
    }

    /**
     * Approach 2: Three-Pass In-Place Sign Marking.
     * Clamps out-of-range values to (n + 1), then flips signs of seen indices.
     * Time Complexity: O(N), Space Complexity: O(1).
     */
    public int firstMissingPositiveSignMark(int[] nums) {
        if (nums == null || nums.length == 0) return 1;
        int[] copy = nums.clone();
        int n = copy.length;

        for (int i = 0; i < n; i++) {
            if (copy[i] <= 0 || copy[i] > n) {
                copy[i] = n + 1;
            }
        }
        for (int i = 0; i < n; i++) {
            int val = Math.abs(copy[i]);
            // Guard copy[val - 1] > 0 makes marking idempotent so duplicates stay negative
            if (val <= n && copy[val - 1] > 0) {
                copy[val - 1] = -copy[val - 1];
            }
        }
        for (int i = 0; i < n; i++) {
            if (copy[i] > 0) {
                return i + 1;
            }
        }
        return n + 1;
    }

    /**
     * Approach 3: HashSet Baseline (Non-Mutating Verification Helper).
     */
    public int firstMissingPositiveSet(int[] nums) {
        Set<Integer> present = new HashSet<>();
        for (int x : nums) {
            if (x > 0) present.add(x);
        }
        int candidate = 1;
        while (present.contains(candidate)) {
            candidate++;
        }
        return candidate;
    }

    /**
     * Helper: Find the K-th missing positive integer across the array (1-indexed k).
     */
    public int kthMissingPositive(int[] nums, int k) {
        int[] copy = nums.clone();
        int n = copy.length;
        for (int i = 0; i < n; i++) {
            while (copy[i] >= 1 && copy[i] <= n && copy[copy[i] - 1] != copy[i]) {
                swap(copy, i, copy[i] - 1);
            }
        }
        Set<Integer> extras = new HashSet<>();
        int missing = 0;
        for (int i = 0; i < n; i++) {
            if (copy[i] != i + 1) {
                if (copy[i] > n) extras.add(copy[i]);
                if (++missing == k) return i + 1;
            }
        }
        int nextVal = n + 1;
        while (true) {
            if (!extras.contains(nextVal) && ++missing == k) {
                return nextVal;
            }
            nextVal++;
        }
    }

    public static void main(String[] args) {
        CyclicIndex_P1_FirstMissingPositive solver =
                new CyclicIndex_P1_FirstMissingPositive();
        int[] a = {3, 4, -1, 1};
        int[] b = {7, 8, 9, 11, 12};
        System.out.println("Cyclic Swap [3,4,-1,1]: " + solver.firstMissingPositive(a.clone()));
        System.out.println("Sign Mark [7,8,9,11,12]: " + solver.firstMissingPositiveSignMark(b));
        System.out.println("HashSet [3,4,-1,1]: " + solver.firstMissingPositiveSet(a));
        System.out.println("2nd Missing Positive [3,4,-1,1]: "
                + solver.kthMissingPositive(new int[]{3, 4, -1, 1}, 2));
    }
}
