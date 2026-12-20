package GameDP_P3_StoneGameIV;

/**
 * LeetCode 1510: Stone Game IV
 * Players remove any non-zero square number of stones (1, 4, 9, ...) from a pile of size n.
 * Return true iff Alice wins under optimal play.
 */
public class GameDP_P3_StoneGameIV {

    /**
     * Approach 1: Bottom-Up Impartial Game State DP (Pull Transitions).
     * State i is Winning iff there exists k >= 1 such that (i - k^2) is Losing.
     * Time Complexity: O(N * sqrt(N)), Space Complexity: O(N).
     */
    public boolean winnerSquareGame(int n) {
        if (n <= 0) return false;
        boolean[] win = new boolean[n + 1];
        for (int i = 1; i <= n; i++) {
            for (int k = 1; k * k <= i; k++) {
                if (!win[i - k * k]) {
                    win[i] = true;
                    break;
                }
            }
        }
        return win[n];
    }
}
