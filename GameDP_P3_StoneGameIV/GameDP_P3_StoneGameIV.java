package GameDP_P3_StoneGameIV;

/**
 * LeetCode 1510: Stone Game IV
 * Players remove any non-zero square number of stones (1, 4, 9, ...) from a pile of size n.
 * Return true iff Alice wins under optimal play.
 */
public class GameDP_P3_StoneGameIV {

    public boolean winnerSquareGame(int n) {
        if (n <= 0) return false;
        boolean[] canWin = new boolean[n + 1];
        return canWin[n];
    }
}
