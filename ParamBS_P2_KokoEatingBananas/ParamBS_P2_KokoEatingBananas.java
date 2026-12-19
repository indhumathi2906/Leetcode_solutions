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

    public int minEatingSpeed(int[] piles, int h) {
        if (piles == null || piles.length == 0) return 0;
        return 1;
    }
}
