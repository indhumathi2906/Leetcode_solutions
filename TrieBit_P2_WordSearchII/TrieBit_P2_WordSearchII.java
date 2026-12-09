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

    private TrieNode buildTrie(String[] words) {
        TrieNode root = new TrieNode();
        for (String w : words) {
            if (w == null || w.isEmpty()) continue;
            TrieNode curr = root;
            for (int i = 0; i < w.length(); i++) {
                int idx = w.charAt(i) - 'a';
                if (curr.children[idx] == null) {
                    curr.children[idx] = new TrieNode();
                }
                curr = curr.children[idx];
            }
            curr.word = w;
        }
        return root;
    }

    public List<String> findWordsTrieDFS(char[][] board, String[] words) {
        TrieNode root = buildTrie(words);
        return root == null ? new ArrayList<>() : new ArrayList<>();
    }
}
