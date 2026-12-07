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

    // Approach 1: Constant-time attack checks using column, (row - col + n), and (row + col) arrays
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

    // Approach 2: Bitwise masks shift main/anti diagonal attacks left/right per row
    public int totalNQueensBitmask(int n) {
        if (n <= 0) return 0;
        return countBitmask(0, (1 << n) - 1, 0, 0, 0);
    }

    private int countBitmask(int row, int allColsMask, int cols, int diag1, int diag2) {
        if (cols == allColsMask) return 1;
        int count = 0;
        int available = allColsMask & ~(cols | diag1 | diag2);
        while (available != 0) {
            int bit = available & -available; // Isolate lowest-set available column bit
            available -= bit;
            count += countBitmask(row + 1, allColsMask, cols | bit, (diag1 | bit) << 1, (diag2 | bit) >> 1);
        }
        return count;
    }

    public List<List<String>> solveNQueensBitmask(int n) {
        List<List<String>> solutions = new ArrayList<>();
        if (n <= 0) return solutions;
        int[] queenCol = new int[n];
        buildBitmaskSolutions(0, n, (1 << n) - 1, 0, 0, 0, queenCol, solutions);
        return solutions;
    }

    private void buildBitmaskSolutions(int row, int n, int allMask, int cols, int d1, int d2,
                                       int[] queenCol, List<List<String>> solutions) {
        if (row == n) {
            List<String> board = new ArrayList<>(n);
            for (int r = 0; r < n; r++) {
                char[] chars = new char[n];
                Arrays.fill(chars, '.');
                chars[queenCol[r]] = 'Q';
                board.add(new String(chars));
            }
            solutions.add(board);
            return;
        }
        int avail = allMask & ~(cols | d1 | d2);
        while (avail != 0) {
            int bit = avail & -avail;
            avail -= bit;
            queenCol[row] = Integer.numberOfTrailingZeros(bit);
            buildBitmaskSolutions(row + 1, n, allMask, cols | bit, (d1 | bit) << 1, (d2 | bit) >> 1, queenCol, solutions);
        }
    }

    public static void main(String[] args) {
        Backtrack_P4_NQueens solver = new Backtrack_P4_NQueens();
        System.out.println("Test 1 N=4 Arrays:  " + solver.solveNQueensArrays(4));
        System.out.println("Test 1 N=4 Bitmask: " + solver.solveNQueensBitmask(4).size());
        System.out.println("Test 2 N=1:         " + solver.solveNQueens(1));
        System.out.println("Test 3 N=8 Count:   " + solver.totalNQueensBitmask(8));
    }
}
