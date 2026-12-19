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
            // Use 64-bit integer ceiling division to avoid overflow and floating-point cost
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
        // Tighten upper bound analytically from spare hours (h - n) across piles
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

    /**
     * Approach 3: Bit-by-Bit Highest-Bit Binary Lifting on Answer Speed.
     * Probes powers of two descending from 2^30 without division midpoint rounding.
     */
    public int minEatingSpeedBitLift(int[] piles, int h) {
        int maxPile = 1;
        for (int p : piles) maxPile = Math.max(maxPile, p);

        int invalidSpeed = 0;
        int bit = Integer.highestOneBit(maxPile);
        while (bit > 0) {
            int cand = invalidSpeed | bit;
            if (cand < maxPile && hoursRequired(piles, cand) > h) {
                invalidSpeed = cand;
            }
            bit >>= 1;
        }
        return invalidSpeed + 1;
    }

    /**
     * Helper: Compute slack hours left over when eating at optimal minimum speed.
     */
    public long leftoverHours(int[] piles, int h) {
        int k = minEatingSpeed(piles, h);
        return h - hoursRequired(piles, k);
    }

    public static void main(String[] args) {
        ParamBS_P2_KokoEatingBananas solver = new ParamBS_P2_KokoEatingBananas();
        int[] piles = {30, 11, 23, 4, 20};
        System.out.println("Standard BS (h=5): " + solver.minEatingSpeed(piles, 5));
        System.out.println("Tight Bounds (h=6): " + solver.minEatingSpeedTightBounds(piles, 6));
        System.out.println("Bit-Lift (h=6): " + solver.minEatingSpeedBitLift(piles, 6));
        System.out.println("Leftover hours (h=6): " + solver.leftoverHours(piles, 6));
    }
}
