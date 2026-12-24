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
            // Restore true positive value because earlier elements may have negated index i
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

    /**
     * Approach 2: Cyclic Swap Placement (Moves Every Unique Value to Index val - 1).
     * Displaced elements staying out of position after swapping are the exact duplicates.
     */
    public List<Integer> findDuplicatesCyclicSwap(int[] nums) {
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

        List<Integer> duplicates = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (copy[i] != i + 1) {
                duplicates.add(copy[i]);
            }
        }
        return duplicates;
    }

    /**
     * Approach 3: In-Place Modulo-N Offset Frequency Encoding.
     * Stores full multiplicity directly inside `nums[(x - 1) % n] += n + 1`.
     */
    public List<Integer> findDuplicatesModuloEncode(int[] nums) {
        int[] copy = nums.clone();
        int n = copy.length;
        int base = n + 1;
        for (int i = 0; i < n; i++) {
            // Modulo `base = n + 1` decodes original value in [1..n] regardless of added offsets
            int orig = copy[i] % base;
            copy[orig - 1] += base;
        }
        List<Integer> duplicates = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (copy[i] / base == 2) {
                duplicates.add(i + 1);
            }
        }
        return duplicates;
    }

    /**
     * Helper: Non-destructive wrapper that finds duplicates without mutating caller's array.
     */
    public List<Integer> findDuplicatesNonMutating(int[] nums) {
        return findDuplicates(nums.clone());
    }

    public static void main(String[] args) {
        CyclicIndex_P3_FindAllDuplicates solver = new CyclicIndex_P3_FindAllDuplicates();
        int[] nums = {4, 3, 2, 7, 8, 2, 3, 1};
        System.out.println("Sign Flipping: " + solver.findDuplicatesNonMutating(nums));
        System.out.println("Cyclic Swap: " + solver.findDuplicatesCyclicSwap(nums));
        System.out.println("Modulo Encoding: " + solver.findDuplicatesModuloEncode(nums));
    }
}
