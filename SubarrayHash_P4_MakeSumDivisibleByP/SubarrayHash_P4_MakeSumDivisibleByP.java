package SubarrayHash_P4_MakeSumDivisibleByP;

import java.util.*;

/**
 * LeetCode 1590: Make Sum Divisible by P
 * Remove the shortest non-empty contiguous subarray (not the whole array)
 * so the sum of remaining elements is divisible by p; return -1 if impossible.
 */
public class SubarrayHash_P4_MakeSumDivisibleByP {

    /**
     * Approach 1: Prefix Remainder Latest-Index HashMap.
     * Finds shortest subarray with sum == (totalSum % p) mod p without removing the whole array.
     * Time Complexity: O(N), Space Complexity: O(min(N, p)).
     */
    public int minSubarray(int[] nums, int p) {
        if (nums == null || nums.length == 0) return 0;
        int targetRem = 0;
        for (int num : nums) {
            targetRem = (targetRem + num) % p;
        }
        if (targetRem == 0) return 0;

        Map<Integer, Integer> latestIdx = new HashMap<>();
        latestIdx.put(0, -1);

        int n = nums.length;
        int curMod = 0;
        int minLen = n;

        for (int i = 0; i < n; i++) {
            curMod = (curMod + nums[i]) % p;
            int neededMod = (curMod - targetRem + p) % p;
            Integer prevIdx = latestIdx.get(neededMod);
            if (prevIdx != null) {
                minLen = Math.min(minLen, i - prevIdx);
            }
            latestIdx.put(curMod, i);
        }
        return minLen == n ? -1 : minLen;
    }

    /**
     * Approach 2: Long-Accumulated Prefix Sum Variant (Reduces Modulo Operations Per Element).
     */
    public int minSubarrayLongSum(int[] nums, int p) {
        long total = 0;
        for (int x : nums) total += x;
        int rem = (int) (total % p);
        if (rem == 0) return 0;

        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        long prefix = 0;
        int minLen = nums.length;

        for (int i = 0; i < nums.length; i++) {
            prefix += nums[i];
            int curMod = (int) (prefix % p);
            int want = (curMod - rem + p) % p;
            Integer idx = map.get(want);
            if (idx != null) {
                minLen = Math.min(minLen, i - idx);
            }
            map.put(curMod, i);
        }
        return minLen == nums.length ? -1 : minLen;
    }
}
