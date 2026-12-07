package Backtrack_P5_WordSearch;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 79: Word Search
 *
 * Given an m x n grid of characters board and a string word, return true if word exists
 * in the grid constructed from sequentially adjacent (horizontal/vertical) cells.
 *
 * Time Complexity: O(M * N * 3^L) where L is word.length()
 * Space Complexity: O(L) recursion stack
 */
public class Backtrack_P5_WordSearch {

    private static final int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public boolean exist(char[][] board, String word) {
        if (board == null || board.length == 0 || board[0].length == 0 || word == null) {
            return false;
        }
        if (word.isEmpty()) return true;
        return existPruned(board, word);
    }

    // Approach 1: Standard DFS marks visited cells temporarily with '#' and restores on backtrack
    public boolean existDFS(char[][] board, String word) {
        int rows = board.length;
        int cols = board[0].length;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (board[r][c] == word.charAt(0) && dfs(board, word, r, c, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    // Approach 2: Reject impossible frequencies early and start DFS from rarer endpoint character
    public boolean existPruned(char[][] board, String word) {
        int rows = board.length;
        int cols = board[0].length;
        if (word.length() > rows * cols) return false;

        int[] freq = new int[128];
        for (char[] row : board) {
            for (char ch : row) freq[ch]++;
        }
        for (int i = 0; i < word.length(); i++) {
            if (--freq[word.charAt(i)] < 0) return false;
        }

        int[] boardCounts = new int[128];
        for (char[] row : board) {
            for (char ch : row) boardCounts[ch]++;
        }
        String searchWord = word;
        if (boardCounts[word.charAt(0)] > boardCounts[word.charAt(word.length() - 1)]) {
            searchWord = new StringBuilder(word).reverse().toString();
        }
        return existDFS(board, searchWord);
    }

    private boolean dfs(char[][] board, String word, int r, int c, int idx) {
        if (idx == word.length()) return true;
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length || board[r][c] != word.charAt(idx)) {
            return false;
        }

        char original = board[r][c];
        board[r][c] = '#'; // Prevent reusing the same cell within current path
        for (int[] dir : DIRECTIONS) {
            if (dfs(board, word, r + dir[0], c + dir[1], idx + 1)) {
                board[r][c] = original;
                return true;
            }
        }
        board[r][c] = original;
        return false;
    }

    public List<String> findWordPath(char[][] board, String word) {
        List<String> path = new ArrayList<>();
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                if (traceDfs(board, word, r, c, 0, path)) {
                    return path;
                }
            }
        }
        return path;
    }

    private boolean traceDfs(char[][] board, String word, int r, int c, int idx, List<String> path) {
        if (idx == word.length()) return true;
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length || board[r][c] != word.charAt(idx)) {
            return false;
        }
        char original = board[r][c];
        board[r][c] = '#';
        path.add("(" + r + "," + c + ")");
        for (int[] dir : DIRECTIONS) {
            if (traceDfs(board, word, r + dir[0], c + dir[1], idx + 1, path)) {
                board[r][c] = original;
                return true;
            }
        }
        path.remove(path.size() - 1);
        board[r][c] = original;
        return false;
    }

    public static void main(String[] args) {
        Backtrack_P5_WordSearch solver = new Backtrack_P5_WordSearch();
        char[][] board = {
            {'A', 'B', 'C', 'E'},
            {'S', 'F', 'C', 'S'},
            {'A', 'D', 'E', 'E'}
        };
        System.out.println("Test 1 ABCCED: " + solver.exist(board, "ABCCED"));
        System.out.println("Test 2 SEE:    " + solver.findWordPath(board, "SEE"));
        System.out.println("Test 3 ABCB:   " + solver.exist(board, "ABCB"));
    }
}
