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

    // 4. LC 1590: Make Sum Divisible by P
    public static int minSubarray(int[] nums, int p) {
        int targetRem = 0;
        for (int x : nums) targetRem = (targetRem + x) % p;
        if (targetRem == 0) return 0;
        Map<Integer, Integer> last = new HashMap<>();
        last.put(0, -1);
        int cur = 0, minLen = nums.length;
        for (int i = 0; i < nums.length; i++) {
            cur = (cur + nums[i]) % p;
            int need = (cur - targetRem + p) % p;
            Integer prev = last.get(need);
            if (prev != null) minLen = Math.min(minLen, i - prev);
            last.put(cur, i);
        }
        return minLen == nums.length ? -1 : minLen;
    }

    // 5. LC 1109: Corporate Flight Bookings
    public static int[] corpFlightBookings(int[][] bookings, int n) {
        int[] res = new int[n];
        for (int[] b : bookings) {
            res[b[0] - 1] += b[2];
            if (b[1] < n) res[b[1]] -= b[2];
        }
        for (int i = 1; i < n; i++) res[i] += res[i - 1];
        return res;
    }

    public static void main(String[] args) {
        System.out.println("Continuous Subarray (k=6): "
                + checkSubarraySum(new int[]{23, 2, 4, 6, 7}, 6));
        System.out.println("Subarrays Div by 5: "
                + subarraysDivByK(new int[]{4, 5, 0, -2, -3, 1}, 5));
        System.out.println("Contiguous Array: "
                + findMaxLength(new int[]{0, 1, 0, 0, 1, 1, 0}));
        System.out.println("Make Sum Divisible by 6: "
                + minSubarray(new int[]{3, 1, 4, 2}, 6));
        System.out.println("Flight Bookings: "
                + Arrays.toString(corpFlightBookings(new int[][]{{1, 2, 10}, {2, 3, 20}, {2, 5, 25}}, 5)));
    }
}
