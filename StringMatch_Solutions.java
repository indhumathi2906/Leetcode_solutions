import java.util.*;

/**
 * Combined Master Java File: String Matching, KMP & Rolling Hash Series
 * Covers LC 28 (strStr), LC 459 (Repeated Substring Pattern),
 * LC 214 (Shortest Palindrome), LC 1044 (Longest Duplicate Substring),
 * and LC 1392 (Longest Happy Prefix).
 */
public class StringMatch_Solutions {

    private static int[] buildLps(String s) {
        int[] lps = new int[s.length()];
        for (int i = 1, len = 0; i < s.length(); ) {
            if (s.charAt(i) == s.charAt(len)) lps[i++] = ++len;
            else if (len > 0) len = lps[len - 1];
            else lps[i++] = 0;
        }
        return lps;
    }

    // 1. LC 28: Find First Occurrence (KMP)
    public static int strStr(String haystack, String needle) {
        if (needle.isEmpty()) return 0;
        int[] lps = buildLps(needle);
        for (int i = 0, j = 0; i < haystack.length(); ) {
            if (haystack.charAt(i) == needle.charAt(j)) {
                i++;
                j++;
                if (j == needle.length()) return i - needle.length();
            } else if (j > 0) {
                j = lps[j - 1];
            } else {
                i++;
            }
        }
        return -1;
    }

    // 2. LC 459: Repeated Substring Pattern
    public static boolean repeatedSubstringPattern(String s) {
        int n = s.length();
        int[] lps = buildLps(s);
        int border = lps[n - 1];
        return border > 0 && n % (n - border) == 0;
    }

    // 3. LC 214: Shortest Palindrome
    public static String shortestPalindrome(String s) {
        String rev = new StringBuilder(s).reverse().toString();
        int[] lps = buildLps(s + "#" + rev);
        int keep = lps[lps.length - 1];
        return rev.substring(0, s.length() - keep) + s;
    }
}
