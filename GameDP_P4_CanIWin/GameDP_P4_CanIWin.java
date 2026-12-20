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
        // When exact sum of all choices equals target, whoever picks last (odd count -> P1) wins
        if (maxSum == desiredTotal) return (maxChoosableInteger & 1) == 1;

        byte[] memo = new byte[1 << maxChoosableInteger];
        return canForceWin(0, desiredTotal, maxChoosableInteger, memo);
    }

    private boolean canForceWin(int usedMask, int remTotal, int maxNum, byte[] memo) {
        if (memo[usedMask] != 0) {
            return memo[usedMask] == 1;
        }
        // Trying larger numbers first triggers immediate >= remTotal wins or shorter subtrees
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

    /**
     * Approach 2: Explicit HashMap Memoization Variant (Sparse Cache for Small Trees).
     */
    public boolean canIWinSparseMap(int maxChoosableInteger, int desiredTotal) {
        if (desiredTotal <= 0) return true;
        int totalSum = maxChoosableInteger * (maxChoosableInteger + 1) / 2;
        if (totalSum < desiredTotal) return false;
        return dfsMap(0, desiredTotal, maxChoosableInteger, new HashMap<>());
    }

    private boolean dfsMap(
            int mask, int rem, int maxNum, Map<Integer, Boolean> memo) {
        Boolean cached = memo.get(mask);
        if (cached != null) return cached;

        for (int pick = 1; pick <= maxNum; pick++) {
            int bit = 1 << (pick - 1);
            if ((mask & bit) != 0) continue;
            if (pick >= rem || !dfsMap(mask | bit, rem - pick, maxNum, memo)) {
                memo.put(mask, true);
                return true;
            }
        }
        memo.put(mask, false);
        return false;
    }

    /**
     * Helper: Find the smallest winning opening move in [1..maxNum], or -1 if impossible.
     */
    public int smallestWinningOpeningMove(int maxChoosableInteger, int desiredTotal) {
        if (desiredTotal <= 0) return 1;
        int maxSum = maxChoosableInteger * (maxChoosableInteger + 1) / 2;
        if (maxSum < desiredTotal) return -1;

        byte[] memo = new byte[1 << maxChoosableInteger];
        for (int pick = 1; pick <= maxChoosableInteger; pick++) {
            int bit = 1 << (pick - 1);
            if (pick >= desiredTotal
                    || !canForceWin(bit, desiredTotal - pick, maxChoosableInteger, memo)) {
                return pick;
            }
        }
        return -1;
    }

    /**
     * Helper: Count how many bitmask game states were explored during full game solve.
     */
    public int countExploredStates(int maxChoosableInteger, int desiredTotal) {
        if (desiredTotal <= 0) return 0;
        int maxSum = maxChoosableInteger * (maxChoosableInteger + 1) / 2;
        if (maxSum < desiredTotal) return 0;
        byte[] memo = new byte[1 << maxChoosableInteger];
        canForceWin(0, desiredTotal, maxChoosableInteger, memo);
        int explored = 0;
        for (byte b : memo) {
            if (b != 0) explored++;
        }
        return explored;
    }

    public static void main(String[] args) {
        GameDP_P4_CanIWin solver = new GameDP_P4_CanIWin();
        System.out.println("canIWin(10, 11) [Bitmask]: " + solver.canIWin(10, 11));
        System.out.println("canIWin(10, 1) [SparseMap]: " + solver.canIWinSparseMap(10, 1));
        System.out.println("canIWin(10, 40) [Bitmask]: " + solver.canIWin(10, 40));
        System.out.println("Smallest opening move (4, 6): "
                + solver.smallestWinningOpeningMove(4, 6));
        System.out.println("Explored states (10, 11): " + solver.countExploredStates(10, 11));
    }
}
