package Backtrack_P4_NQueens;

import java.util.ArrayList;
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
        return new ArrayList<>();
    }
}
