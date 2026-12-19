package ParamBS_P2_KokoEatingBananas;

/**
 * LeetCode 875: Koko Eating Bananas
 * Find the minimum integer eating speed k (bananas/hour) so all piles
 * can be finished within h hours.
 */
public class ParamBS_P2_KokoEatingBananas {

    private long hoursRequired(int[] piles, int speed) {
        long hours = 0;
        for (int pile : piles) {
            hours += (pile + speed - 1L) / speed;
        }
        return hours;
    }

    /**
     * Approach 1: Standard Parametric Binary Search [1, maxPile].
     * Time Complexity: O(N log maxPile), Space Complexity: O(1).
     */
    public int minEatingSpeed(int[] piles, int h) {
        if (piles == null || piles.length == 0) return 0;
        int maxPile = 1;
        for (int p : piles) {
            maxPile = Math.max(maxPile, p);
        }
        if (h == piles.length) return maxPile;

        int lo = 1;
        int hi = maxPile;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (hoursRequired(piles, mid) <= h) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    /**
     * Approach 2: Tightened Mathematical Bounds Search.
     * Speed must be at least ceil(totalBananas / h) and at most ceil(totalBananas / (h - n + 1)).
     */
    public int minEatingSpeedTightBounds(int[] piles, int h) {
        int n = piles.length;
        long total = 0;
        int maxPile = 1;
        for (int p : piles) {
            total += p;
            maxPile = Math.max(maxPile, p);
        }
        if (h <= n) return maxPile;

        int lo = (int) Math.max(1L, (total + h - 1) / h);
        int hi = (int) Math.min(maxPile, (total - 1) / (h - n + 1) + 1);
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (hoursRequired(piles, mid) <= h) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }
}
