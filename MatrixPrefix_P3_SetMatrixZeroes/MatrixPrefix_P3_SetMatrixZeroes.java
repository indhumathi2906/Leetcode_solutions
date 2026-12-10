package MatrixPrefix_P3_SetMatrixZeroes;

import java.util.Arrays;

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

    // Approach 1: Separate firstRowZero/firstColZero flags prevent [0][0] collision
    public void setZeroesInPlace(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        boolean firstRowZero = false;
        boolean firstColZero = false;

        for (int c = 0; c < cols; c++) {
            if (matrix[0][c] == 0) firstRowZero = true;
        }
        for (int r = 0; r < rows; r++) {
            if (matrix[r][0] == 0) firstColZero = true;
        }

        // Record interior zeroes onto row 0 and col 0 before mutating interior cells
        for (int r = 1; r < rows; r++) {
            for (int c = 1; c < cols; c++) {
                if (matrix[r][c] == 0) {
                    matrix[r][0] = 0;
                    matrix[0][c] = 0;
                }
            }
        }

        for (int r = 1; r < rows; r++) {
            for (int c = 1; c < cols; c++) {
                if (matrix[r][0] == 0 || matrix[0][c] == 0) {
                    matrix[r][c] = 0;
                }
            }
        }

        if (firstRowZero) {
            for (int c = 0; c < cols; c++) matrix[0][c] = 0;
        }
        if (firstColZero) {
            for (int r = 0; r < rows; r++) matrix[r][0] = 0;
        }
    }

    // Approach 2: Explicit boolean marker arrays for O(M + N) clarity
    public void setZeroesMarkerArrays(int[][] matrix) {
        int rows = matrix.length, cols = matrix[0].length;
        boolean[] zeroRow = new boolean[rows];
        boolean[] zeroCol = new boolean[cols];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (matrix[r][c] == 0) {
                    zeroRow[r] = true;
                    zeroCol[c] = true;
                }
            }
        }
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (zeroRow[r] || zeroCol[c]) {
                    matrix[r][c] = 0;
                }
            }
        }
    }

    public static int[][] copyMatrix(int[][] m) {
        int[][] copy = new int[m.length][];
        for (int i = 0; i < m.length; i++) copy[i] = m[i].clone();
        return copy;
    }

    public static void main(String[] args) {
        MatrixPrefix_P3_SetMatrixZeroes solver = new MatrixPrefix_P3_SetMatrixZeroes();
        int[][] m1 = {{0, 1, 2, 0}, {3, 4, 5, 2}, {1, 3, 1, 5}};
        int[][] m2 = copyMatrix(m1);
        solver.setZeroesInPlace(m1);
        solver.setZeroesMarkerArrays(m2);
        System.out.println("Test 1 InPlace: " + Arrays.deepToString(m1));
        System.out.println("Test 1 Markers: " + Arrays.deepToString(m2));
    }
}
