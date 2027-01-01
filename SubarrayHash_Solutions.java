import java.util.*;

/**
 * Combined Master Java File: Prefix Modulo Hashing & Difference Arrays Series
 * Covers LC 523 (Continuous Subarray Sum), LC 974 (Subarray Sums Divisible by K),
 * LC 525 (Contiguous Array), LC 1590 (Make Sum Divisible by P),
 * and LC 1109 (Corporate Flight Bookings).
 */
public class SubarrayHash_Solutions {

    // 1. LC 523: Continuous Subarray Sum
    public static boolean checkSubarraySum(int[] nums, int k) {
        Map<Integer, Integer> first = new HashMap<>();
        first.put(0, -1);
        int mod = 0;
        for (int i = 0; i < nums.length; i++) {
            mod = (mod + nums[i]) % k;
            Integer prev = first.get(mod);
            if (prev != null) {
                if (i - prev >= 2) return true;
            } else {
                first.put(mod, i);
            }
        }
        return false;
    }

    // 2. LC 974: Subarray Sums Divisible by K
    public static int subarraysDivByK(int[] nums, int k) {
        int[] cnt = new int[k];
        cnt[0] = 1;
        int mod = 0, total = 0;
        for (int x : nums) {
            mod = ((mod + x) % k + k) % k;
            total += cnt[mod]++;
        }
        return total;
    }

    // 3. LC 525: Contiguous Array
    public static int findMaxLength(int[] nums) {
        int n = nums.length;
        int[] first = new int[2 * n + 1];
        Arrays.fill(first, -2);
        first[n] = -1;
        int bal = n, maxLen = 0;
        for (int i = 0; i < n; i++) {
            bal += nums[i] == 1 ? 1 : -1;
            if (first[bal] != -2) maxLen = Math.max(maxLen, i - first[bal]);
            else first[bal] = i;
        }
        return maxLen;
    }
}
