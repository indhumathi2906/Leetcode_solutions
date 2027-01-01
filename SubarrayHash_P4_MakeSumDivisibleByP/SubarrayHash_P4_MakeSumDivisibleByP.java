package SubarrayHash_P4_MakeSumDivisibleByP;

import java.util.*;

/**
 * LeetCode 1590: Make Sum Divisible by P
 * Remove the shortest non-empty contiguous subarray (not the whole array)
 * so the sum of remaining elements is divisible by p; return -1 if impossible.
 */
public class SubarrayHash_P4_MakeSumDivisibleByP {

    public int minSubarray(int[] nums, int p) {
        if (nums == null || nums.length == 0) return 0;
        int totalMod = 0;
        for (int num : nums) {
            totalMod = (totalMod + num) % p;
        }
        return totalMod == 0 ? 0 : -1;
    }
}
