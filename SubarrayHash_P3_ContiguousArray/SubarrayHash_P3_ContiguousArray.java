package SubarrayHash_P3_ContiguousArray;

import java.util.*;

/**
 * LeetCode 525: Contiguous Array
 * Return the maximum length of a contiguous subarray of a binary array
 * containing an equal number of 0s and 1s.
 */
public class SubarrayHash_P3_ContiguousArray {

    /**
     * Approach 1: Fixed Offset Array `int[2 * N + 1]` Tracking Zero-One Balance.
     * Replaces HashMap boxing with direct O(1) array indexing centered at `offset = N`.
     * Time Complexity: O(N), Space Complexity: O(N).
     */
    public int findMaxLength(int[] nums) {
        if (nums == null || nums.length < 2) return 0;
        int n = nums.length;
        int[] firstIndex = new int[2 * n + 1];
        Arrays.fill(firstIndex, -2);
        // -2 marks unvisited balance states since valid prefix index -1 represents empty prefix
        firstIndex[n] = -1;

        int balance = n;
        int maxLen = 0;
        for (int i = 0; i < n; i++) {
            // Mapping 0 -> -1 and 1 -> +1 transforms equal count into zero-sum subarray detection
            balance += (nums[i] == 1) ? 1 : -1;
            if (firstIndex[balance] != -2) {
                maxLen = Math.max(maxLen, i - firstIndex[balance]);
            } else {
                firstIndex[balance] = i;
            }
        }
        return maxLen;
    }

    /**
     * Approach 2: HashMap Earliest Balance Index Tracker.
     * Extends naturally to non-binary inputs without fixing a [-N..N] bound.
     */
    public int findMaxLengthHashMap(int[] nums) {
        if (nums == null || nums.length < 2) return 0;
        Map<Integer, Integer> seen = new HashMap<>();
        seen.put(0, -1);

        int balance = 0;
        int best = 0;
        for (int i = 0; i < nums.length; i++) {
            balance += (nums[i] == 1) ? 1 : -1;
            Integer prev = seen.get(balance);
            if (prev != null) {
                best = Math.max(best, i - prev);
            } else {
                seen.put(balance, i);
            }
        }
        return best;
    }

    /**
     * Helper: Count total contiguous subarrays having equal numbers of 0s and 1s.
     */
    public long countBalancedSubarrays(int[] nums) {
        int n = nums.length;
        int[] freq = new int[2 * n + 1];
        freq[n] = 1;
        int balance = n;
        long total = 0;
        for (int bit : nums) {
            balance += (bit == 1) ? 1 : -1;
            total += freq[balance];
            freq[balance]++;
        }
        return total;
    }

    /**
     * Helper: Return [start, end] bounds of a longest equal-0/1 subarray.
     */
    public int[] longestBalancedBounds(int[] nums) {
        Map<Integer, Integer> first = new HashMap<>();
        first.put(0, -1);
        int bal = 0, bestLen = 0, bestL = -1, bestR = -1;
        for (int i = 0; i < nums.length; i++) {
            bal += (nums[i] == 1) ? 1 : -1;
            Integer prev = first.get(bal);
            if (prev != null) {
                if (i - prev > bestLen) {
                    bestLen = i - prev;
                    bestL = prev + 1;
                    bestR = i;
                }
            } else {
                first.put(bal, i);
            }
        }
        return bestLen == 0 ? new int[0] : new int[]{bestL, bestR};
    }

    public static void main(String[] args) {
        SubarrayHash_P3_ContiguousArray solver = new SubarrayHash_P3_ContiguousArray();
        int[] nums = {0, 1, 0, 0, 1, 1, 0};
        System.out.println("Offset Array MaxLen: " + solver.findMaxLength(nums));
        System.out.println("HashMap MaxLen: " + solver.findMaxLengthHashMap(nums));
        System.out.println("Total Balanced Subarrays: " + solver.countBalancedSubarrays(nums));
        System.out.println("Longest Span Bounds: "
                + Arrays.toString(solver.longestBalancedBounds(nums)));
    }
}
