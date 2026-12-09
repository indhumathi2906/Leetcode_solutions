package TrieBit_P1_ImplementTrie;

/**
 * LeetCode 208: Implement Trie (Prefix Tree)
 *
 * Implement a Trie with insert, search, and startsWith operations in O(L) time per call.
 *
 * Time Complexity: O(L) per operation where L is word/prefix length
 * Space Complexity: O(Total Characters)
 */
public class TrieBit_P1_ImplementTrie {

    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd;
    }

    private final TrieNode root;

    public TrieBit_P1_ImplementTrie() {
        this.root = new TrieNode();
    }

    public void insert(String word) {
        if (word == null || word.isEmpty()) return;
    }
}
