import java.util.*;

/**
 * Combined Master Java File: Binary Search on Answer & Parametric Optimization Series
 * Covers LC 410 (Split Array Largest Sum), LC 875 (Koko Eating Bananas),
 * LC 1011 (Capacity To Ship Packages Within D Days), LC 1552 (Magnetic Force),
 * and LC 719 (Find K-th Smallest Pair Distance).
 */
public class ParamBS_Solutions {

    // 1. LC 410: Split Array Largest Sum
    public static int splitArray(int[] nums, int k) {
        int lo = 0, hi = 0;
        for (int x : nums) {
            lo = Math.max(lo, x);
            hi += x;
        }
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2, parts = 1, cur = 0;
            for (int x : nums) {
                if (cur + x > mid) {
                    parts++;
                    cur = x;
                } else {
                    cur += x;
                }
            }
            if (parts <= k) hi = mid;
            else lo = mid + 1;
        }
        return lo;
    }

    // 2. LC 875: Koko Eating Bananas
    public static int minEatingSpeed(int[] piles, int h) {
        int lo = 1, hi = 1;
        for (int p : piles) hi = Math.max(hi, p);
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            long hours = 0;
            for (int p : piles) hours += (p + mid - 1L) / mid;
            if (hours <= h) hi = mid;
            else lo = mid + 1;
        }
        return lo;
    }

    // 3. LC 1011: Capacity To Ship Packages Within D Days
    public static int shipWithinDays(int[] weights, int days) {
        return splitArray(weights, days);
    }
}
