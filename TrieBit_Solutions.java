import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Combined Master File: Tries & Bit Manipulation Series (5 Classic Problems)
 * Covers LC 208, LC 212, LC 421, LC 338, and LC 137.
 */
public class TrieBit_Solutions {

    // 1. LeetCode 208: Implement Trie
    public static class Trie {
        private static class Node {
            Node[] next = new Node[26];
            boolean isEnd;
        }

        private final Node root = new Node();

        public void insert(String word) {
            Node cur = root;
            for (int i = 0; i < word.length(); i++) {
                int idx = word.charAt(i) - 'a';
                if (cur.next[idx] == null) cur.next[idx] = new Node();
                cur = cur.next[idx];
            }
            cur.isEnd = true;
        }

        public boolean search(String word) {
            Node n = find(word);
            return n != null && n.isEnd;
        }

        public boolean startsWith(String prefix) {
            return find(prefix) != null;
        }

        private Node find(String s) {
            Node cur = root;
            for (int i = 0; i < s.length(); i++) {
                cur = cur.next[s.charAt(i) - 'a'];
                if (cur == null) return null;
            }
            return cur;
        }
    }

    // 2. LeetCode 212: Word Search II
    private static class WordNode {
        WordNode[] next = new WordNode[26];
        String word;
    }

    public static List<String> findWords(char[][] board, String[] words) {
        WordNode root = new WordNode();
        for (String w : words) {
            WordNode cur = root;
            for (char c : w.toCharArray()) {
                if (cur.next[c - 'a'] == null) cur.next[c - 'a'] = new WordNode();
                cur = cur.next[c - 'a'];
            }
            cur.word = w;
        }
        List<String> res = new ArrayList<>();
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                dfsBoard(board, r, c, root, res);
            }
        }
        return res;
    }

    private static void dfsBoard(char[][] b, int r, int c, WordNode node, List<String> res) {
        char ch = b[r][c];
        if (ch == '#' || node.next[ch - 'a'] == null) return;
        node = node.next[ch - 'a'];
        if (node.word != null) { res.add(node.word); node.word = null; }
        b[r][c] = '#';
        if (r > 0) dfsBoard(b, r - 1, c, node, res);
        if (c > 0) dfsBoard(b, r, c - 1, node, res);
        if (r + 1 < b.length) dfsBoard(b, r + 1, c, node, res);
        if (c + 1 < b[0].length) dfsBoard(b, r, c + 1, node, res);
        b[r][c] = ch;
    }

    // 3. LeetCode 421: Maximum XOR of Two Numbers
    public static int findMaximumXOR(int[] nums) {
        class BitNode { BitNode[] next = new BitNode[2]; }
        BitNode root = new BitNode();
        int best = 0;
        for (int num : nums) {
            BitNode ins = root, qry = root;
            int curXor = 0;
            for (int b = 30; b >= 0; b--) {
                int bit = (num >>> b) & 1;
                if (ins.next[bit] == null) ins.next[bit] = new BitNode();
                ins = ins.next[bit];
                if (qry.next[bit ^ 1] != null) { curXor |= (1 << b); qry = qry.next[bit ^ 1]; }
                else qry = qry.next[bit];
            }
            best = Math.max(best, curXor);
        }
        return best;
    }

    // 4. LeetCode 338: Counting Bits
    public static int[] countBits(int n) {
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) dp[i] = dp[i >> 1] + (i & 1);
        return dp;
    }

    // 5. LeetCode 137: Single Number II
    public static int singleNumber(int[] nums) {
        int ones = 0, twos = 0;
        for (int n : nums) {
            ones = (ones ^ n) & ~twos;
            twos = (twos ^ n) & ~ones;
        }
        return ones;
    }

    public static void main(String[] args) {
        Trie trie = new Trie();
        trie.insert("apple");
        System.out.println("P1 Trie Search:  " + trie.search("apple"));
        char[][] board = {{'o','a','a','n'},{'e','t','a','e'},{'i','h','k','r'},{'i','f','l','v'}};
        System.out.println("P2 Word Search:  " + findWords(board, new String[]{"oath","eat"}));
        System.out.println("P3 Max XOR:      " + findMaximumXOR(new int[]{3,10,5,25,2,8}));
        System.out.println("P4 Count Bits:   " + Arrays.toString(countBits(5)));
        System.out.println("P5 Single NumII: " + singleNumber(new int[]{2,2,3,2}));
    }
}
