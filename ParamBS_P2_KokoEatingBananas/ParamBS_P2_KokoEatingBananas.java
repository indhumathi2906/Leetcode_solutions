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
}
