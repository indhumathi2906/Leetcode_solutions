package MatrixPrefix_P1_RotateImage;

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
}
