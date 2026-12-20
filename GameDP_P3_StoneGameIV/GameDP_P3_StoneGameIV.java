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

    /**
     * Approach 2: Forward-Push Losing-State Propagation.
     * Avoids scanning squares from winning states; pushes only from P-positions (win[i] == false).
     * Time Complexity: O(N * sqrt(N)) worst case, much faster in practice since most states win.
     */
    public boolean winnerSquareGameForwardPush(int n) {
        if (n <= 0) return false;
        boolean[] win = new boolean[n + 1];
        for (int i = 0; i < n; i++) {
            // Only P-positions (win[i] == false) mark reachable future states as N-positions
            if (win[i]) continue;
            for (int k = 1; i + k * k <= n; k++) {
                win[i + k * k] = true;
            }
        }
        return win[n];
    }

    /**
     * Approach 3: Top-Down Memoized Search (Trying Largest Square Jumps First).
     */
    public boolean winnerSquareGameMemo(int n) {
        Boolean[] memo = new Boolean[n + 1];
        memo[0] = false;
        return dfsWin(n, memo);
    }

    private boolean dfsWin(int rem, Boolean[] memo) {
        if (memo[rem] != null) return memo[rem];
        int maxRoot = (int) Math.sqrt(rem);
        // Trying larger square steps first accelerates finding a losing child in sparse recursion
        for (int k = maxRoot; k >= 1; k--) {
            if (!dfsWin(rem - k * k, memo)) {
                memo[rem] = true;
                return true;
            }
        }
        memo[rem] = false;
        return false;
    }

    /**
     * Helper: Find an optimal winning square move for `n`, or -1 if `n` is a losing P-position.
     */
    public int firstWinningSquareMove(int n) {
        boolean[] win = new boolean[n + 1];
        for (int i = 0; i < n; i++) {
            if (!win[i]) {
                for (int k = 1; i + k * k <= n; k++) {
                    win[i + k * k] = true;
                }
            }
        }
        if (!win[n]) return -1;
        for (int k = 1; k * k <= n; k++) {
            if (!win[n - k * k]) return k * k;
        }
        return -1;
    }

    public static void main(String[] args) {
        GameDP_P3_StoneGameIV solver = new GameDP_P3_StoneGameIV();
        int[] cases = {1, 2, 4, 7, 17};
        for (int n : cases) {
            System.out.println("n=" + n + " -> Pull: " + solver.winnerSquareGame(n)
                    + ", Push: " + solver.winnerSquareGameForwardPush(n)
                    + ", Memo: " + solver.winnerSquareGameMemo(n)
                    + ", FirstMove: " + solver.firstWinningSquareMove(n));
        }
    }
}
