package SubarrayHash_P2_SubarraySumsDivisibleByK;

import java.util.*;

/**
 * LeetCode 974: Subarray Sums Divisible by K
 * Count the number of non-empty contiguous subarrays whose sum is divisible by k.
 */
public class SubarrayHash_P2_SubarraySumsDivisibleByK {

    private int positiveMod(int value, int k) {
        int rem = value % k;
        // Java `%` preserves negative sign on negative dividends, so fold into [0 .. k-1]
        return rem < 0 ? rem + k : rem;
    }

    /**
     * Approach 1: Fixed-Size Remainder Frequency Array `int[k]` (Zero HashMap Overhead).
     * Pairs matching prefix remainders in [0 .. k-1] on the fly.
     * Time Complexity: O(N), Space Complexity: O(k).
     */
    public int subarraysDivByK(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k == 0) return 0;
        int absK = Math.abs(k);
        int[] remCount = new int[absK];
        remCount[0] = 1;

        int mod = 0;
        int totalSubarrays = 0;
        for (int num : nums) {
            mod = positiveMod(mod + num, absK);
            totalSubarrays += remCount[mod];
            remCount[mod]++;
        }
        return totalSubarrays;
    }

    /**
     * Approach 2: Combinatorial Two-Pass Bucket Sum (`count * (count - 1) / 2`).
     * Builds full prefix remainder histogram first, then sums combinations per bucket.
     */
    public int subarraysDivByKCombinatorial(int[] nums, int k) {
        int absK = Math.abs(k);
        int[] buckets = new int[absK];
        buckets[0] = 1;
        int mod = 0;
        for (int num : nums) {
            mod = positiveMod(mod + num, absK);
            buckets[mod]++;
        }
        long count = 0;
        for (int freq : buckets) {
            // Any pair of prefix indices sharing the same remainder mod k yields a divisible subarray
            count += (long) freq * (freq - 1) / 2;
        }
        return (int) count;
    }

    /**
     * Approach 3: Sparse Remainder HashMap Variant (Better Memory When `k >> N`).
     */
    public int subarraysDivByKSparseMap(int[] nums, int k) {
        int absK = Math.abs(k);
        Map<Integer, Integer> counts = new HashMap<>();
        counts.put(0, 1);
        int mod = 0;
        int ans = 0;
        for (int x : nums) {
            mod = positiveMod(mod + x, absK);
            int seen = counts.getOrDefault(mod, 0);
            ans += seen;
            counts.put(mod, seen + 1);
        }
        return ans;
    }

    /**
     * Helper: Find the length of the LONGEST contiguous subarray divisible by k.
     */
    public int longestDivisibleSubarrayLength(int[] nums, int k) {
        int absK = Math.abs(k);
        int[] firstPos = new int[absK];
        Arrays.fill(firstPos, Integer.MIN_VALUE);
        firstPos[0] = -1;
        int mod = 0;
        int maxLen = 0;
        for (int i = 0; i < nums.length; i++) {
            mod = positiveMod(mod + nums[i], absK);
            if (firstPos[mod] != Integer.MIN_VALUE) {
                maxLen = Math.max(maxLen, i - firstPos[mod]);
            } else {
                firstPos[mod] = i;
            }
        }
        return maxLen;
    }

    public static void main(String[] args) {
        SubarrayHash_P2_SubarraySumsDivisibleByK solver =
                new SubarrayHash_P2_SubarraySumsDivisibleByK();
        int[] nums = {4, 5, 0, -2, -3, 1};
        System.out.println("Freq Array (k=5): " + solver.subarraysDivByK(nums, 5));
        System.out.println("Combinatorial (k=5): " + solver.subarraysDivByKCombinatorial(nums, 5));
        System.out.println("Sparse Map (k=5): " + solver.subarraysDivByKSparseMap(nums, 5));
        System.out.println("Longest Divisible Len (k=5): "
                + solver.longestDivisibleSubarrayLength(nums, 5));
    }
}
