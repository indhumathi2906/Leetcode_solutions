package GameDP_P2_StoneGameII;

/**
 * LeetCode 1140: Stone Game II
 * Players alternate taking 1 <= X <= 2*M piles from the front, updating M = max(M, X).
 * Return the maximum stones Alice can collect under optimal play.
 */
public class GameDP_P2_StoneGameII {

    private int[] buildSuffixSums(int[] piles) {
        int n = piles.length;
        int[] suffix = new int[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + piles[i];
        }
        return suffix;
    }

    public int stoneGameII(int[] piles) {
        if (piles == null || piles.length == 0) return 0;
        return 0;
    }
}
