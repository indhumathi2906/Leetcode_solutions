package Backtrack_P5_WordSearch;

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

    public boolean exist(char[][] board, String word) {
        if (board == null || board.length == 0 || board[0].length == 0 || word == null) {
            return false;
        }
        if (word.isEmpty()) return true;
        return existDFS(board, word);
    }

    public boolean existDFS(char[][] board, String word) {
        return false;
    }
}
