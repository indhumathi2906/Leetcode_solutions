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
        List<Integer> result = new ArrayList<>();
        int top = 0, bottom = matrix.length - 1;
        int left = 0, right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {
            for (int c = left; c <= right; c++) result.add(matrix[top][c]);
            top++;

            for (int r = top; r <= bottom; r++) result.add(matrix[r][right]);
            right--;

            if (top <= bottom) {
                for (int c = right; c >= left; c--) result.add(matrix[bottom][c]);
                bottom--;
            }
            if (left <= right) {
                for (int r = bottom; r >= top; r--) result.add(matrix[r][left]);
                left++;
            }
        }
        return result;
    }
}
