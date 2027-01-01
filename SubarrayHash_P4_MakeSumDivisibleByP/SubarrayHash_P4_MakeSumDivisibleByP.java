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
            // Solving (curMod - prevMod) % p == targetRem yields needed prevMod = (curMod - targetRem + p) % p
            int neededMod = (curMod - targetRem + p) % p;
            Integer prevIdx = latestIdx.get(neededMod);
            if (prevIdx != null) {
                minLen = Math.min(minLen, i - prevIdx);
            }
            // Always overwrite with latest index `i` so any future match produces the shortest window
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

    /**
     * Helper: Return [start, end] index bounds of the shortest subarray to delete, or empty if none/0.
     */
    public int[] shortestRemovalBounds(int[] nums, int p) {
        int rem = 0;
        for (int x : nums) rem = (rem + x) % p;
        if (rem == 0) return new int[0];

        Map<Integer, Integer> lastSeen = new HashMap<>();
        lastSeen.put(0, -1);
        int cur = 0, n = nums.length, bestLen = n, bestL = -1, bestR = -1;

        for (int i = 0; i < n; i++) {
            cur = (cur + nums[i]) % p;
            int needed = (cur - rem + p) % p;
            Integer prev = lastSeen.get(needed);
            if (prev != null && i - prev < bestLen) {
                bestLen = i - prev;
                bestL = prev + 1;
                bestR = i;
            }
            lastSeen.put(cur, i);
        }
        return bestLen == n ? new int[0] : new int[]{bestL, bestR};
    }

    /**
     * Helper: Return total remaining sum after removing the minimal target subarray.
     */
    public long remainingDivisibleSum(int[] nums, int p) {
        int[] bounds = shortestRemovalBounds(nums, p);
        long total = 0;
        for (int x : nums) total += x;
        if (bounds.length == 0) return total % p == 0 ? total : -1L;
        long removed = 0;
        for (int i = bounds[0]; i <= bounds[1]; i++) removed += nums[i];
        return total - removed;
    }

    public static void main(String[] args) {
        SubarrayHash_P4_MakeSumDivisibleByP solver =
                new SubarrayHash_P4_MakeSumDivisibleByP();
        int[] nums1 = {3, 1, 4, 2};
        int[] nums2 = {6, 3, 5, 2};
        System.out.println("Min Subarray [3,1,4,2], p=6: " + solver.minSubarray(nums1, 6));
        System.out.println("Long Sum [6,3,5,2], p=9: " + solver.minSubarrayLongSum(nums2, 9));
        System.out.println("Removal Bounds [3,1,4,2], p=6: "
                + Arrays.toString(solver.shortestRemovalBounds(nums1, 6)));
        System.out.println("Remaining Divisible Sum: "
                + solver.remainingDivisibleSum(nums1, 6));
    }
}
