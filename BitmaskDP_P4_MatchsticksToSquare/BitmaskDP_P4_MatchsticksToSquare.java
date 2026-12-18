package BitmaskDP_P4_MatchsticksToSquare;

import java.util.*;

/**
 * LeetCode 473: Matchsticks to Square
 * Determine whether all matchsticks can be arranged into 4 equal-length sides of a square.
 */
public class BitmaskDP_P4_MatchsticksToSquare {

    public boolean makesquare(int[] matchsticks) {
        if (matchsticks == null || matchsticks.length < 4) return false;
        long sum = 0;
        int maxStick = 0;
        for (int len : matchsticks) {
            sum += len;
            maxStick = Math.max(maxStick, len);
        }
        if (sum % 4 != 0) return false;
        long side = sum / 4;
        return maxStick <= side;
    }
}
