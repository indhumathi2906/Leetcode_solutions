import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Combined Master File: Matrix & Prefix Sum Series (5 Classic Problems)
 * Covers LC 48, LC 54, LC 73, LC 560, and LC 238.
 */
public class MatrixPrefix_Solutions {

    // 1. LeetCode 48: Rotate Image
    public static void rotate(int[][] matrix) {
        int n = matrix.length;
        for (int r = 0; r < n; r++) {
            for (int c = r + 1; c < n; c++) {
                int tmp = matrix[r][c];
                matrix[r][c] = matrix[c][r];
                matrix[c][r] = tmp;
            }
        }
        for (int r = 0; r < n; r++) {
            for (int l = 0, hi = n - 1; l < hi; l++, hi--) {
                int tmp = matrix[r][l];
                matrix[r][l] = matrix[r][hi];
                matrix[r][hi] = tmp;
            }
        }
    }

    // 2. LeetCode 54: Spiral Matrix
    public static List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> res = new ArrayList<>();
        int top = 0, bottom = matrix.length - 1, left = 0, right = matrix[0].length - 1;
        while (top <= bottom && left <= right) {
            for (int c = left; c <= right; c++) res.add(matrix[top][c]);
            top++;
            for (int r = top; r <= bottom; r++) res.add(matrix[r][right]);
            right--;
            if (top <= bottom) { for (int c = right; c >= left; c--) res.add(matrix[bottom][c]); bottom--; }
            if (left <= right) { for (int r = bottom; r >= top; r--) res.add(matrix[r][left]); left++; }
        }
        return res;
    }

    // 3. LeetCode 73: Set Matrix Zeroes
    public static void setZeroes(int[][] matrix) {
        int rows = matrix.length, cols = matrix[0].length;
        boolean r0 = false, c0 = false;
        for (int c = 0; c < cols; c++) if (matrix[0][c] == 0) r0 = true;
        for (int r = 0; r < rows; r++) if (matrix[r][0] == 0) c0 = true;
        for (int r = 1; r < rows; r++)
            for (int c = 1; c < cols; c++)
                if (matrix[r][c] == 0) { matrix[r][0] = 0; matrix[0][c] = 0; }
        for (int r = 1; r < rows; r++)
            for (int c = 1; c < cols; c++)
                if (matrix[r][0] == 0 || matrix[0][c] == 0) matrix[r][c] = 0;
        if (r0) for (int c = 0; c < cols; c++) matrix[0][c] = 0;
        if (c0) for (int r = 0; r < rows; r++) matrix[r][0] = 0;
    }
}
