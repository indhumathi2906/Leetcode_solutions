import java.util.*;

/**
 * Combined Master Java File: Palindrome Algorithms, Manacher & String DP Series
 * Covers LC 5 (Longest Palindromic Substring), LC 647 (Palindromic Substrings),
 * LC 131 (Palindrome Partitioning), LC 680 (Valid Palindrome II),
 * and LC 1312 (Minimum Insertion Steps to Make a String Palindrome).
 */
public class Palindrome_Solutions {

    // 1. LC 5: Longest Palindromic Substring (Expand Around Center)
    public static String longestPalindrome(String s) {
        if (s.length() <= 1) return s;
        int start = 0, len = 1;
        for (int i = 0; i < s.length(); i++) {
            int l1 = expand(s, i, i), l2 = expand(s, i, i + 1);
            int cur = Math.max(l1, l2);
            if (cur > len) {
                len = cur;
                start = i - (cur - 1) / 2;
            }
        }
        return s.substring(start, start + len);
    }

    private static int expand(String s, int l, int r) {
        while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
            l--;
            r++;
        }
        return r - l - 1;
    }

    // 2. LC 647: Palindromic Substrings (Manacher O(N))
    public static int countSubstrings(String s) {
        char[] t = new char[2 * s.length() + 3];
        t[0] = '^';
        int idx = 1;
        for (int i = 0; i < s.length(); i++) {
            t[idx++] = '#';
            t[idx++] = s.charAt(i);
        }
        t[idx++] = '#';
        t[idx] = '$';
        int[] p = new int[t.length];
        int center = 0, right = 0, total = 0;
        for (int i = 1; i < t.length - 1; i++) {
            if (i < right) p[i] = Math.min(right - i, p[2 * center - i]);
            while (t[i + 1 + p[i]] == t[i - 1 - p[i]]) p[i]++;
            if (i + p[i] > right) {
                center = i;
                right = i + p[i];
            }
            total += (p[i] + 1) / 2;
        }
        return total;
    }

    // 3. LC 131: Palindrome Partitioning
    public static List<List<String>> partition(String s) {
        int n = s.length();
        boolean[][] dp = new boolean[n][n];
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                dp[i][j] = s.charAt(i) == s.charAt(j) && (j - i <= 2 || dp[i + 1][j - 1]);
            }
        }
        List<List<String>> res = new ArrayList<>();
        backtrack(s, 0, dp, new ArrayList<>(), res);
        return res;
    }

    private static void backtrack(
            String s, int start, boolean[][] dp, List<String> cur, List<List<String>> res) {
        if (start == s.length()) {
            res.add(new ArrayList<>(cur));
            return;
        }
        for (int end = start; end < s.length(); end++) {
            if (dp[start][end]) {
                cur.add(s.substring(start, end + 1));
                backtrack(s, end + 1, dp, cur, res);
                cur.remove(cur.size() - 1);
            }
        }
    }

    // 4. LC 680: Valid Palindrome II
    public static boolean validPalindrome(String s) {
        int l = 0, r = s.length() - 1;
        while (l < r) {
            if (s.charAt(l) != s.charAt(r)) {
                return isPal(s, l + 1, r) || isPal(s, l, r - 1);
            }
            l++;
            r--;
        }
        return true;
    }

    private static boolean isPal(String s, int l, int r) {
        while (l < r) if (s.charAt(l++) != s.charAt(r--)) return false;
        return true;
    }

    // 5. LC 1312: Minimum Insertion Steps to Make a String Palindrome
    public static int minInsertions(String s) {
        int n = s.length();
        int[] dp = new int[n];
        for (int i = n - 2; i >= 0; i--) {
            int prev = 0;
            for (int j = i + 1; j < n; j++) {
                int tmp = dp[j];
                dp[j] = s.charAt(i) == s.charAt(j) ? prev : 1 + Math.min(dp[j], dp[j - 1]);
                prev = tmp;
            }
        }
        return dp[n - 1];
    }

    public static void main(String[] args) {
        System.out.println("Longest Pal ('babad'): " + longestPalindrome("babad"));
        System.out.println("Count Palindromes ('aaa'): " + countSubstrings("aaa"));
        System.out.println("Partitions ('aab'): " + partition("aab"));
        System.out.println("Valid Pal II ('abca'): " + validPalindrome("abca"));
        System.out.println("Min Insertions ('mbadm'): " + minInsertions("mbadm"));
    }
}
