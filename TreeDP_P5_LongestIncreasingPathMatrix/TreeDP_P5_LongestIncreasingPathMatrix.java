package TreeDP_P5_LongestIncreasingPathMatrix;

import java.util.*;

/**
 * LeetCode 329: Longest Increasing Path in a Matrix (DAG DP)
 * Find the length of the longest strictly increasing 4-directional path in a matrix.
 */
public class TreeDP_P5_LongestIncreasingPathMatrix {

    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int longestIncreasingPath(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return 0;
        }
        return 1;
    }
}
