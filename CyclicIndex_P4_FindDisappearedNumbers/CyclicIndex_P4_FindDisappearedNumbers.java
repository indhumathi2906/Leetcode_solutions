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
            // Flip positive marker strictly once so duplicates leave nums[idx] negative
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

    /**
     * Approach 2: Cyclic Placement Swap Variant.
     * Time Complexity: O(N), Space Complexity: O(1) extra (on mutable array).
     */
    public List<Integer> findDisappearedCyclicSort(int[] nums) {
        int[] copy = nums.clone();
        int n = copy.length;
        for (int i = 0; i < n; i++) {
            while (copy[i] != copy[copy[i] - 1]) {
                int target = copy[i] - 1;
                int tmp = copy[i];
                copy[i] = copy[target];
                copy[target] = tmp;
            }
        }
        List<Integer> missing = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (copy[i] != i + 1) {
                missing.add(i + 1);
            }
        }
        return missing;
    }

    /**
     * Approach 3: Modulo `(n + 1)` Addition Marking Preserving Original Magnitudes.
     * Restores original input array cleanly before returning.
     */
    public List<Integer> findDisappearedNonDestructive(int[] nums) {
        int n = nums.length;
        int mod = n + 1;
        for (int i = 0; i < n; i++) {
            int val = nums[i] % mod;
            nums[val - 1] += mod;
        }
        List<Integer> missing = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (nums[i] < mod) {
                missing.add(i + 1);
            }
            // Undo added mod multiples so input array matches its original state on exit
            nums[i] %= mod;
        }
        return missing;
    }

    /**
     * Helper: Partition both missing AND duplicated numbers [1..N] in one pass (LC 645 generalized).
     */
    public int[] summaryStats(int[] nums) {
        int missingCount = findDisappearedCyclicSort(nums).size();
        int distinctCount = nums.length - missingCount;
        return new int[]{distinctCount, missingCount};
    }

    public static void main(String[] args) {
        CyclicIndex_P4_FindDisappearedNumbers solver =
                new CyclicIndex_P4_FindDisappearedNumbers();
        int[] nums = {4, 3, 2, 7, 8, 2, 3, 1};
        System.out.println("Sign Mark: " + solver.findDisappearedNumbers(nums.clone()));
        System.out.println("Cyclic Sort: " + solver.findDisappearedCyclicSort(nums));
        System.out.println("Non-Destructive Modulo: "
                + solver.findDisappearedNonDestructive(nums));
        System.out.println("Distinct vs Missing: " + Arrays.toString(solver.summaryStats(nums)));
    }
}
