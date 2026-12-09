package TrieBit_P2_WordSearchII;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 212: Word Search II
 *
 * Given an m x n board of characters and a list of strings words,
 * return all words on the board formed by sequentially adjacent cells.
 *
 * Time Complexity: O(M * N * 4 * 3^(L-1))
 * Space Complexity: O(Total Word Characters)
 */
public class TrieBit_P2_WordSearchII {

    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word;
    }

    public List<String> findWords(char[][] board, String[] words) {
        if (board == null || board.length == 0 || board[0].length == 0 || words == null || words.length == 0) {
            return new ArrayList<>();
        }
        return findWordsTrieDFS(board, words);
    }

    public List<String> findWordsTrieDFS(char[][] board, String[] words) {
        return new ArrayList<>();
    }
}
