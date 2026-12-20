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
        if (nums == null || nums.length <= 2 || (nums.length & 1) == 0) {
            return true;
        }
        int n = nums.length;
        int[] dp = nums.clone();

        for (int i = n - 2; i >= 0; i--) {
            for (int j = i + 1; j < n; j++) {
                int takeLeft = nums[i] - dp[j];
                int takeRight = nums[j] - dp[j - 1];
                dp[j] = Math.max(takeLeft, takeRight);
            }
        }
        return dp[n - 1] >= 0;
    }
}
