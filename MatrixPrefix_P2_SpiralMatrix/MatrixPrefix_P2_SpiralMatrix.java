package MatrixPrefix_P2_SpiralMatrix;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 54: Spiral Matrix
 *
 * Given an m x n matrix, return all elements of the matrix in clockwise spiral order.
 *
 * Time Complexity: O(M * N)
 * Space Complexity: O(1) extra space beyond output list
 */
public class MatrixPrefix_P2_SpiralMatrix {

    public List<Integer> spiralOrder(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return new ArrayList<>();
        }
        return spiralOrderBoundaries(matrix);
    }

    public List<Integer> spiralOrderBoundaries(int[][] matrix) {
        return new ArrayList<>();
    }
}
