package MatrixPrefix_P2_SpiralMatrix;

import java.util.ArrayList;
import java.util.Arrays;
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

    // Approach 1: Shrink four boundaries inward while guarding bottom/left against single-row/col duplicates
    public List<Integer> spiralOrderBoundaries(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        int top = 0, bottom = matrix.length - 1;
        int left = 0, right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {
            for (int c = left; c <= right; c++) result.add(matrix[top][c]);
            top++;

            for (int r = top; r <= bottom; r++) result.add(matrix[r][right]);
            right--;

            if (top <= bottom) { // Avoid re-scanning top row on 1xN matrices
                for (int c = right; c >= left; c--) result.add(matrix[bottom][c]);
                bottom--;
            }
            if (left <= right) { // Avoid re-scanning right column on Mx1 matrices
                for (int r = bottom; r >= top; r--) result.add(matrix[r][left]);
                left++;
            }
        }
        return result;
    }

    // Approach 2: Turn 90 degrees clockwise whenever next step exits grid or hits visited cell
    public List<Integer> spiralOrderSimulation(int[][] matrix) {
        int rows = matrix.length, cols = matrix[0].length;
        boolean[][] seen = new boolean[rows][cols];
        int[][] dirs = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

        List<Integer> result = new ArrayList<>(rows * cols);
        int r = 0, c = 0, dirIdx = 0;

        for (int step = 0; step < rows * cols; step++) {
            result.add(matrix[r][c]);
            seen[r][c] = true;
            int nr = r + dirs[dirIdx][0];
            int nc = c + dirs[dirIdx][1];
            if (nr < 0 || nr >= rows || nc < 0 || nc >= cols || seen[nr][nc]) {
                dirIdx = (dirIdx + 1) % 4;
                nr = r + dirs[dirIdx][0];
                nc = c + dirs[dirIdx][1];
            }
            r = nr;
            c = nc;
        }
        return result;
    }

    public int[][] generateSpiralMatrix(int n) {
        int[][] grid = new int[n][n];
        int top = 0, bottom = n - 1, left = 0, right = n - 1;
        int val = 1;
        while (top <= bottom && left <= right) {
            for (int c = left; c <= right; c++) grid[top][c] = val++;
            top++;
            for (int r = top; r <= bottom; r++) grid[r][right] = val++;
            right--;
            if (top <= bottom) {
                for (int c = right; c >= left; c--) grid[bottom][c] = val++;
                bottom--;
            }
            if (left <= right) {
                for (int r = bottom; r >= top; r--) grid[r][left] = val++;
                left++;
            }
        }
        return grid;
    }

    public static void main(String[] args) {
        MatrixPrefix_P2_SpiralMatrix solver = new MatrixPrefix_P2_SpiralMatrix();
        int[][] matrix = {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}};
        System.out.println("Test 1 Boundaries: " + solver.spiralOrderBoundaries(matrix));
        System.out.println("Test 1 Simulation: " + solver.spiralOrderSimulation(matrix));
        System.out.println("Test 2 Generated:  " + Arrays.deepToString(solver.generateSpiralMatrix(3)));
    }
}
