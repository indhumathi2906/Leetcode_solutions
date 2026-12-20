package GameDP_P4_CanIWin;

import java.util.*;

/**
 * LeetCode 464: Can I Win
 * Players pick unused integers 1..maxChoosableInteger without replacement until
 * the running total reaches >= desiredTotal. Determine if First Player forces a win.
 */
public class GameDP_P4_CanIWin {

    /**
     * Approach 1: Bitmask Memoized Negamax Search Over Used Numbers.
     * `usedMask` uniquely determines the remaining target without needing it in cache key.
     * Time Complexity: O(M * 2^M), Space Complexity: O(2^M).
     */
    public boolean canIWin(int maxChoosableInteger, int desiredTotal) {
        if (desiredTotal <= 0) return true;
        int maxSum = maxChoosableInteger * (maxChoosableInteger + 1) / 2;
        if (maxSum < desiredTotal) return false;
        if (maxSum == desiredTotal) return (maxChoosableInteger & 1) == 1;

        byte[] memo = new byte[1 << maxChoosableInteger];
        return canForceWin(0, desiredTotal, maxChoosableInteger, memo);
    }

    private boolean canForceWin(int usedMask, int remTotal, int maxNum, byte[] memo) {
        if (memo[usedMask] != 0) {
            return memo[usedMask] == 1;
        }
        for (int num = maxNum; num >= 1; num--) {
            int bit = 1 << (num - 1);
            if ((usedMask & bit) != 0) continue;
            if (num >= remTotal || !canForceWin(usedMask | bit, remTotal - num, maxNum, memo)) {
                memo[usedMask] = 1;
                return true;
            }
        }
        memo[usedMask] = -1;
        return false;
    }
}
