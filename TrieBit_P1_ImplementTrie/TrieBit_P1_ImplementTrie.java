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
        TrieNode curr = root;
        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            if (curr.children[idx] == null) {
                curr.children[idx] = new TrieNode();
            }
            curr = curr.children[idx];
        }
        curr.isEnd = true;
    }

    public boolean search(String word) {
        TrieNode node = findNode(word);
        return node != null && node.isEnd;
    }

    public boolean startsWith(String prefix) {
        return findNode(prefix) != null;
    }

    private TrieNode findNode(String key) {
        if (key == null) return null;
        TrieNode curr = root;
        for (int i = 0; i < key.length(); i++) {
            int idx = key.charAt(i) - 'a';
            if (idx < 0 || idx >= 26 || curr.children[idx] == null) {
                return null;
            }
            curr = curr.children[idx];
        }
        return curr;
    }
}
