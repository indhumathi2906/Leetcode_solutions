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
    }
}
