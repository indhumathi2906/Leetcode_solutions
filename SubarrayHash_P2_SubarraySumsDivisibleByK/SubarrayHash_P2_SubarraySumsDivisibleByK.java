package SubarrayHash_P2_SubarraySumsDivisibleByK;

import java.util.*;

/**
 * LeetCode 974: Subarray Sums Divisible by K
 * Count the number of non-empty contiguous subarrays whose sum is divisible by k.
 */
public class SubarrayHash_P2_SubarraySumsDivisibleByK {

    private int positiveMod(int value, int k) {
        int rem = value % k;
        return rem < 0 ? rem + k : rem;
    }

    public int subarraysDivByK(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k == 0) return 0;
        return 0;
    }
}
