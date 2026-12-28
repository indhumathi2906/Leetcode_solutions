package GridDP_P5_MinFallingPathSum;

import java.util.*;

/**
 * LeetCode 931: Minimum Falling Path Sum
 * Choose one cell from each row moving diagonally-left, straight-down, or diagonally-right
 * (|c_next - c_cur| <= 1) to minimize total path sum.
 */
public class GridDP_P5_MinFallingPathSum {

    public int minFallingPathSum(int[][] matrix) {
        if (matrix == null || matrix.length == 0) return 0;
        int n = matrix.length;
        if (n == 1) return matrix[0][0];
        return 0;
    }
}
