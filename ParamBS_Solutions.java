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

    // 4. LC 1552: Magnetic Force Between Two Balls
    public static int maxDistance(int[] position, int m) {
        int[] sorted = position.clone();
        Arrays.sort(sorted);
        int lo = 1, hi = (sorted[sorted.length - 1] - sorted[0]) / (m - 1);
        while (lo < hi) {
            int mid = lo + (hi - lo + 1) / 2;
            int placed = 1, last = sorted[0];
            for (int i = 1; i < sorted.length; i++) {
                if (sorted[i] - last >= mid) {
                    placed++;
                    last = sorted[i];
                }
            }
            if (placed >= m) lo = mid;
            else hi = mid - 1;
        }
        return lo;
    }

    // 5. LC 719: Find K-th Smallest Pair Distance
    public static int smallestDistancePair(int[] nums, int k) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int lo = 0, hi = sorted[sorted.length - 1] - sorted[0];
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2, count = 0, left = 0;
            for (int right = 0; right < sorted.length; right++) {
                while (sorted[right] - sorted[left] > mid) left++;
                count += right - left;
            }
            if (count >= k) hi = mid;
            else lo = mid + 1;
        }
        return lo;
    }

    public static void main(String[] args) {
        System.out.println("Split Array (k=2): " + splitArray(new int[]{7, 2, 5, 10, 8}, 2));
        System.out.println("Koko Speed (h=8): " + minEatingSpeed(new int[]{3, 6, 7, 11}, 8));
        System.out.println("Ship Days (5): "
                + shipWithinDays(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, 5));
        System.out.println("Magnetic Force (m=3): " + maxDistance(new int[]{1, 2, 3, 4, 7}, 3));
        System.out.println("Kth Pair Dist (k=3): "
                + smallestDistancePair(new int[]{1, 6, 1, 9, 4}, 3));
    }
}
