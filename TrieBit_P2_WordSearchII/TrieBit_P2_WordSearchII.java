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

    private static final int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        int childCount;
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
                    curr.childCount++;
                }
                curr = curr.children[idx];
            }
            curr.word = w;
        }
        return root;
    }

    public List<String> findWordsTrieDFS(char[][] board, String[] words) {
        List<String> found = new ArrayList<>();
        TrieNode root = buildTrie(words);

        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                dfs(board, r, c, root, found);
            }
        }
        return found;
    }

    private void dfs(char[][] board, int r, int c, TrieNode parent, List<String> found) {
        char ch = board[r][c];
        if (ch == '#' || parent.children[ch - 'a'] == null) return;

        TrieNode curr = parent.children[ch - 'a'];
        if (curr.word != null) {
            found.add(curr.word);
            curr.word = null; // Prevent duplicate matches across alternative board paths
        }

        if (curr.childCount > 0) {
            board[r][c] = '#';
            for (int[] dir : DIRECTIONS) {
                int nr = r + dir[0], nc = c + dir[1];
                if (nr >= 0 && nr < board.length && nc >= 0 && nc < board[0].length) {
                    dfs(board, nr, nc, curr, found);
                }
            }
            board[r][c] = ch;
        }

        // Prune dead leaf nodes bottom-up so exhausted prefixes are skipped immediately
        if (curr.childCount == 0 && curr.word == null) {
            parent.children[ch - 'a'] = null;
            parent.childCount--;
        }
    }

    public static void main(String[] args) {
        TrieBit_P2_WordSearchII solver = new TrieBit_P2_WordSearchII();
        char[][] board = {
            {'o', 'a', 'a', 'n'},
            {'e', 't', 'a', 'e'},
            {'i', 'h', 'k', 'r'},
            {'i', 'f', 'l', 'v'}
        };
        String[] words = {"oath", "pea", "eat", "rain"};
        System.out.println("Test 1 Found Words: " + solver.findWords(board, words));
        System.out.println("Test 2 Empty Words: " + solver.findWords(board, new String[0]));
    }
}
