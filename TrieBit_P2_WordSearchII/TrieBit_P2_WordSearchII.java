package TrieBit_P2_WordSearchII;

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
}
