package TrieBit_P1_ImplementTrie;

import java.util.HashMap;
import java.util.Map;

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

    // Approach 2: Sparse HashMap nodes trade small lookup overhead for arbitrary Unicode support
    public static class GenericTrie {
        private static class Node {
            Map<Character, Node> next = new HashMap<>();
            boolean isWord;
        }

        private final Node head = new Node();

        public void insert(String word) {
            if (word == null) return;
            Node curr = head;
            for (int i = 0; i < word.length(); i++) {
                curr = curr.next.computeIfAbsent(word.charAt(i), k -> new Node());
            }
            curr.isWord = true;
        }

        public boolean search(String word) {
            Node curr = head;
            for (int i = 0; i < word.length(); i++) {
                curr = curr.next.get(word.charAt(i));
                if (curr == null) return false;
            }
            return curr.isWord;
        }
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

    public boolean searchWithWildcard(String pattern) {
        return matchWildcard(pattern, 0, root);
    }

    private boolean matchWildcard(String pattern, int pos, TrieNode node) {
        if (node == null) return false;
        if (pos == pattern.length()) return node.isEnd;
        char ch = pattern.charAt(pos);
        if (ch == '.') {
            for (TrieNode child : node.children) {
                if (child != null && matchWildcard(pattern, pos + 1, child)) return true;
            }
            return false;
        }
        int idx = ch - 'a';
        return idx >= 0 && idx < 26 && matchWildcard(pattern, pos + 1, node.children[idx]);
    }

    // Shared prefix traversal avoids duplicating lookup loops between search() and startsWith()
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

    public static void main(String[] args) {
        TrieBit_P1_ImplementTrie trie = new TrieBit_P1_ImplementTrie();
        trie.insert("apple");
        System.out.println("Test 1 Search apple:   " + trie.search("apple"));
        System.out.println("Test 2 Search app:     " + trie.search("app"));
        System.out.println("Test 3 Prefix app:     " + trie.startsWith("app"));
        System.out.println("Test 4 Wildcard a..le: " + trie.searchWithWildcard("a..le"));
    }
}
