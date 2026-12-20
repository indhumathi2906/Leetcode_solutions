import java.util.*;

/**
 * Combined Master Java File: Game Theory, Minimax & Retrograde BFS Series
 * Covers LC 486 (Predict the Winner), LC 1140 (Stone Game II),
 * LC 1510 (Stone Game IV), LC 464 (Can I Win), and LC 913 (Cat and Mouse).
 */
public class GameDP_Solutions {

    // 1. LC 486: Predict the Winner
    public static boolean predictTheWinner(int[] nums) {
        if (nums.length % 2 == 0) return true;
        int n = nums.length;
        int[] dp = nums.clone();
        for (int i = n - 2; i >= 0; i--) {
            for (int j = i + 1; j < n; j++) {
                dp[j] = Math.max(nums[i] - dp[j], nums[j] - dp[j - 1]);
            }
        }
        return dp[n - 1] >= 0;
    }

    // 2. LC 1140: Stone Game II
    public static int stoneGameII(int[] piles) {
        int n = piles.length;
        int[] suffix = new int[n + 1];
        for (int i = n - 1; i >= 0; i--) suffix[i] = suffix[i + 1] + piles[i];
        int[][] dp = new int[n + 1][n + 1];
        for (int i = n - 1; i >= 0; i--) {
            for (int m = 1; m <= n; m++) {
                if (i + 2 * m >= n) {
                    dp[i][m] = suffix[i];
                } else {
                    int minOpp = Integer.MAX_VALUE;
                    for (int x = 1; x <= 2 * m; x++) {
                        minOpp = Math.min(minOpp, dp[i + x][Math.min(n, Math.max(m, x))]);
                    }
                    dp[i][m] = suffix[i] - minOpp;
                }
            }
        }
        return dp[0][1];
    }

    // 3. LC 1510: Stone Game IV
    public static boolean winnerSquareGame(int n) {
        boolean[] win = new boolean[n + 1];
        for (int i = 0; i < n; i++) {
            if (!win[i]) {
                for (int k = 1; i + k * k <= n; k++) win[i + k * k] = true;
            }
        }
        return win[n];
    }

    // 4. LC 464: Can I Win
    public static boolean canIWin(int maxChoosableInteger, int desiredTotal) {
        if (desiredTotal <= 0) return true;
        int sum = maxChoosableInteger * (maxChoosableInteger + 1) / 2;
        if (sum < desiredTotal) return false;
        if (sum == desiredTotal) return (maxChoosableInteger & 1) == 1;
        return dfsWinMask(0, desiredTotal, maxChoosableInteger, new byte[1 << maxChoosableInteger]);
    }

    private static boolean dfsWinMask(int mask, int rem, int maxNum, byte[] memo) {
        if (memo[mask] != 0) return memo[mask] == 1;
        for (int pick = maxNum; pick >= 1; pick--) {
            int bit = 1 << (pick - 1);
            if ((mask & bit) == 0 && (pick >= rem || !dfsWinMask(mask | bit, rem - pick, maxNum, memo))) {
                memo[mask] = 1;
                return true;
            }
        }
        memo[mask] = -1;
        return false;
    }

    // 5. LC 913: Cat and Mouse
    public static int catMouseGame(int[][] graph) {
        int n = graph.length;
        int[][][] res = new int[n][n][2];
        int[][][] deg = new int[n][n][2];
        for (int m = 0; m < n; m++) {
            for (int c = 1; c < n; c++) {
                deg[m][c][0] = graph[m].length;
                deg[m][c][1] = graph[c].length;
                for (int x : graph[c]) if (x == 0) deg[m][c][1]--;
            }
        }
        Deque<int[]> q = new ArrayDeque<>();
        for (int i = 1; i < n; i++) {
            for (int t = 0; t < 2; t++) {
                res[0][i][t] = 1;
                q.offer(new int[]{0, i, t, 1});
                res[i][i][t] = 2;
                q.offer(new int[]{i, i, t, 2});
            }
        }
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int m = cur[0], c = cur[1], t = cur[2], w = cur[3];
            int pt = 1 - t;
            if (pt == 0) {
                for (int pm : graph[m]) {
                    if (res[pm][c][0] == 0 && (w == 1 || --deg[pm][c][0] == 0)) {
                        res[pm][c][0] = w;
                        q.offer(new int[]{pm, c, 0, w});
                    }
                }
            } else {
                for (int pc : graph[c]) {
                    if (pc != 0 && res[m][pc][1] == 0 && (w == 2 || --deg[m][pc][1] == 0)) {
                        res[m][pc][1] = w;
                        q.offer(new int[]{m, pc, 1, w});
                    }
                }
            }
        }
        return res[1][2][0];
    }

    public static void main(String[] args) {
        System.out.println("Predict Winner [1,5,2]: " + predictTheWinner(new int[]{1, 5, 2}));
        System.out.println("Stone Game II: " + stoneGameII(new int[]{2, 7, 9, 4, 4}));
        System.out.println("Stone Game IV (n=7): " + winnerSquareGame(7));
        System.out.println("Can I Win (10, 11): " + canIWin(10, 11));
        System.out.println("Cat & Mouse Draw Graph: "
                + catMouseGame(new int[][]{{2, 5}, {3}, {0, 4, 5}, {1, 4, 5}, {2, 3}, {0, 2, 3}}));
    }
}
