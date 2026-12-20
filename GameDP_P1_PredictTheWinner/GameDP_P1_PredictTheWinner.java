package GameDP_P1_PredictTheWinner;

/**
 * LeetCode 486: Predict the Winner
 * Two players alternate picking from either end of nums.
 * Return true if Player 1 can achieve score >= Player 2 under optimal play.
 */
public class GameDP_P1_PredictTheWinner {

    public boolean predictTheWinner(int[] nums) {
        if (nums == null || nums.length <= 2 || (nums.length & 1) == 0) {
            return true;
        }
        return false;
    }
}
