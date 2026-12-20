package GameDP_P1_PredictTheWinner;

/**
 * LeetCode 486: Predict the Winner
 * Two players alternate picking from either end of nums.
 * Return true if Player 1 can achieve score >= Player 2 under optimal play.
 */
public class GameDP_P1_PredictTheWinner {

    /**
     * Approach 1: Space-Optimized 1D Score-Delta Interval DP.
     * dp[j] holds best (currentPlayer - opponent) score margin for subarray [i..j].
     * Time Complexity: O(N^2), Space Complexity: O(N).
     */
    public boolean predictTheWinner(int[] nums) {
        // Even-length arrays let Player 1 force control of either all even or all odd indices
        if (nums == null || nums.length <= 2 || (nums.length & 1) == 0) {
            return true;
        }
        int n = nums.length;
        int[] dp = nums.clone();

        for (int i = n - 2; i >= 0; i--) {
            for (int j = i + 1; j < n; j++) {
                int takeLeft = nums[i] - dp[j];
                int takeRight = nums[j] - dp[j - 1];
                // dp[j] before overwrite equals dp[i+1][j]; dp[j-1] already reflects row i
                dp[j] = Math.max(takeLeft, takeRight);
            }
        }
        return dp[n - 1] >= 0;
    }

    /**
     * Approach 2: Explicit 2D Interval Minimax DP Table.
     * Time Complexity: O(N^2), Space Complexity: O(N^2).
     */
    public boolean predictTheWinner2D(int[] nums) {
        int n = nums.length;
        int[][] dp = new int[n][n];
        for (int i = 0; i < n; i++) dp[i][i] = nums[i];

        for (int len = 2; len <= n; len++) {
            for (int l = 0; l + len <= n; l++) {
                int r = l + len - 1;
                dp[l][r] = Math.max(nums[l] - dp[l + 1][r], nums[r] - dp[l][r - 1]);
            }
        }
        return dp[0][n - 1] >= 0;
    }

    /**
     * Approach 3: Top-Down Memoized Score-Margin Search.
     */
    public boolean predictTheWinnerMemo(int[] nums) {
        int n = nums.length;
        Integer[][] memo = new Integer[n][n];
        return bestMargin(nums, 0, n - 1, memo) >= 0;
    }

    private int bestMargin(int[] nums, int l, int r, Integer[][] memo) {
        if (l == r) return nums[l];
        if (memo[l][r] != null) return memo[l][r];
        int margin = Math.max(
                nums[l] - bestMargin(nums, l + 1, r, memo),
                nums[r] - bestMargin(nums, l, r - 1, memo));
        memo[l][r] = margin;
        return margin;
    }

    /**
     * Helper: Compute Player 1's exact optimal score margin (P1 - P2).
     */
    public int optimalScoreDifference(int[] nums) {
        int n = nums.length;
        int[] dp = nums.clone();
        for (int i = n - 2; i >= 0; i--) {
            for (int j = i + 1; j < n; j++) {
                dp[j] = Math.max(nums[i] - dp[j], nums[j] - dp[j - 1]);
            }
        }
        return dp[n - 1];
    }

    public static void main(String[] args) {
        GameDP_P1_PredictTheWinner solver = new GameDP_P1_PredictTheWinner();
        int[] a = {1, 5, 2};
        int[] b = {1, 5, 233, 7};
        System.out.println("1D DP [1,5,2]: " + solver.predictTheWinner(a));
        System.out.println("2D DP [1,5,233,7]: " + solver.predictTheWinner2D(b));
        System.out.println("Memo [1,5,2]: " + solver.predictTheWinnerMemo(a));
        System.out.println("Score Margin [1,5,2]: " + solver.optimalScoreDifference(a));
    }
}
