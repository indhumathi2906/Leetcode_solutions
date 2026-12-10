package MatrixPrefix_P3_SetMatrixZeroes;

/**
 * LeetCode 73: Set Matrix Zeroes
 *
 * Given an m x n integer matrix, if an element is 0, set its entire row and column to 0's
 * in-place with O(1) extra space.
 *
 * Time Complexity: O(M * N)
 * Space Complexity: O(1) in-place / O(M + N) marker arrays
 */
public class MatrixPrefix_P3_SetMatrixZeroes {

    public void setZeroes(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return;
        }
        setZeroesInPlace(matrix);
    }

    public void setZeroesInPlace(int[][] matrix) {
    }
}
