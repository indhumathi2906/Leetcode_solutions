package MatrixPrefix_P1_RotateImage;

import java.util.Arrays;

/**
 * LeetCode 48: Rotate Image
 *
 * You are given an n x n 2D matrix representing an image; rotate the image
 * by 90 degrees clockwise in-place without allocating another 2D matrix.
 *
 * Time Complexity: O(N^2)
 * Space Complexity: O(1)
 */
public class MatrixPrefix_P1_RotateImage {

    public void rotate(int[][] matrix) {
        if (matrix == null || matrix.length <= 1) {
            return;
        }
        rotateTransposeReverse(matrix);
    }

    // Approach 1: (r, c) -> (c, r) -> (c, n - 1 - r) equals 90-degree clockwise rotation
    public void rotateTransposeReverse(int[][] matrix) {
        int n = matrix.length;
        for (int r = 0; r < n; r++) {
            for (int c = r + 1; c < n; c++) {
                int tmp = matrix[r][c];
                matrix[r][c] = matrix[c][r];
                matrix[c][r] = tmp;
            }
        }
        for (int r = 0; r < n; r++) {
            int left = 0, right = n - 1;
            while (left < right) {
                int tmp = matrix[r][left];
                matrix[r][left++] = matrix[r][right];
                matrix[r][right--] = tmp;
            }
        }
    }

    // Approach 2: Direct single-pass 4-element cycle swap per concentric ring
    public void rotateFourWayRing(int[][] matrix) {
        int n = matrix.length;
        for (int layer = 0; layer < n / 2; layer++) {
            int first = layer;
            int last = n - 1 - layer;
            for (int i = first; i < last; i++) {
                int offset = i - first;
                int top = matrix[first][i];
                matrix[first][i] = matrix[last - offset][first];
                matrix[last - offset][first] = matrix[last][last - offset];
                matrix[last][last - offset] = matrix[i][last];
                matrix[i][last] = top;
            }
        }
    }

    public void rotateCounterClockwise(int[][] matrix) {
        int n = matrix.length;
        for (int r = 0; r < n; r++) {
            int left = 0, right = n - 1;
            while (left < right) {
                int tmp = matrix[r][left];
                matrix[r][left++] = matrix[r][right];
                matrix[r][right--] = tmp;
            }
        }
        for (int r = 0; r < n; r++) {
            for (int c = r + 1; c < n; c++) {
                int tmp = matrix[r][c];
                matrix[r][c] = matrix[c][r];
                matrix[c][r] = tmp;
            }
        }
    }

    private static int[][] copyMatrix(int[][] m) {
        int[][] copy = new int[m.length][];
        for (int i = 0; i < m.length; i++) copy[i] = m[i].clone();
        return copy;
    }

    public static void main(String[] args) {
        MatrixPrefix_P1_RotateImage solver = new MatrixPrefix_P1_RotateImage();
        int[][] m1 = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int[][] m2 = copyMatrix(m1);
        int[][] m3 = copyMatrix(m1);
        solver.rotateTransposeReverse(m1);
        solver.rotateFourWayRing(m2);
        solver.rotateCounterClockwise(m3);
        System.out.println("Test 1 Transpose+Rev: " + Arrays.deepToString(m1));
        System.out.println("Test 1 Four-Way Ring: " + Arrays.deepToString(m2));
        System.out.println("Test 2 CCW 90deg:     " + Arrays.deepToString(m3));
    }
}
