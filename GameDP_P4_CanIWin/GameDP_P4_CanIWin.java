package GameDP_P4_CanIWin;

import java.util.*;

/**
 * LeetCode 464: Can I Win
 * Players pick unused integers 1..maxChoosableInteger without replacement until
 * the running total reaches >= desiredTotal. Determine if First Player forces a win.
 */
public class GameDP_P4_CanIWin {

    public boolean canIWin(int maxChoosableInteger, int desiredTotal) {
        if (desiredTotal <= 0) return true;
        int maxSum = maxChoosableInteger * (maxChoosableInteger + 1) / 2;
        if (maxSum < desiredTotal) return false;
        if (maxSum == desiredTotal) return (maxChoosableInteger & 1) == 1;
        return false;
    }
}
