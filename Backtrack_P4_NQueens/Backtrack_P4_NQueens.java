package Backtrack_P4_NQueens;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode 51: N-Queens
 *
 * Place n queens on an n x n chessboard such that no two queens attack each other.
 * Return all distinct valid board configurations.
 *
 * Time Complexity: O(N!)
 * Space Complexity: O(N^2) board / O(N) constraint tracking
 */
public class Backtrack_P4_NQueens {

    public List<List<String>> solveNQueens(int n) {
        if (n <= 0) {
            return new ArrayList<>();
        }
        return solveNQueensArrays(n);
    }

    public List<List<String>> solveNQueensArrays(int n) {
        List<List<String>> solutions = new ArrayList<>();
        char[][] board = new char[n][n];
        for (char[] row : board) Arrays.fill(row, '.');

        boolean[] cols = new boolean[n];
        boolean[] diagMain = new boolean[2 * n];
        boolean[] diagAnti = new boolean[2 * n];

        placeQueens(0, n, board, cols, diagMain, diagAnti, solutions);
        return solutions;
    }

    private void placeQueens(int row, int n, char[][] board, boolean[] cols,
                             boolean[] diagMain, boolean[] diagAnti, List<List<String>> solutions) {
        if (row == n) {
            solutions.add(renderBoard(board));
            return;
        }
        for (int col = 0; col < n; col++) {
            int d1 = row - col + n;
            int d2 = row + col;
            if (cols[col] || diagMain[d1] || diagAnti[d2]) continue;

            board[row][col] = 'Q';
            cols[col] = diagMain[d1] = diagAnti[d2] = true;
            placeQueens(row + 1, n, board, cols, diagMain, diagAnti, solutions);
            cols[col] = diagMain[d1] = diagAnti[d2] = false;
            board[row][col] = '.';
        }
    }

    private List<String> renderBoard(char[][] board) {
        List<String> rows = new ArrayList<>(board.length);
        for (char[] row : board) {
            rows.add(new String(row));
        }
        return rows;
    }
}
