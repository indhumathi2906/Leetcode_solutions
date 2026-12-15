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

    // 4. LC 1044: Longest Duplicate Substring (Binary Search + Rolling Hash)
    public static String longestDupSubstring(String s) {
        int n = s.length(), lo = 1, hi = n - 1, bestIdx = -1, bestLen = 0;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            int hit = findDup(s, mid);
            if (hit != -1) {
                bestIdx = hit;
                bestLen = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return bestIdx == -1 ? "" : s.substring(bestIdx, bestIdx + bestLen);
    }

    private static int findDup(String s, int len) {
        final long base = 31L, mod = 1_000_000_007L;
        long h = 0L, pow = 1L;
        for (int i = 0; i < len; i++) {
            h = (h * base + (s.charAt(i) - 'a' + 1)) % mod;
            if (i > 0) pow = (pow * base) % mod;
        }
        Map<Long, List<Integer>> map = new HashMap<>();
        map.computeIfAbsent(h, k -> new ArrayList<>()).add(0);
        for (int start = 1; start <= s.length() - len; start++) {
            h = (h - ((s.charAt(start - 1) - 'a' + 1) * pow) % mod + mod) % mod;
            h = (h * base + (s.charAt(start + len - 1) - 'a' + 1)) % mod;
            List<Integer> list = map.get(h);
            if (list != null) {
                for (int prev : list) {
                    if (s.regionMatches(prev, s, start, len)) return start;
                }
                list.add(start);
            } else {
                List<Integer> entry = new ArrayList<>(1);
                entry.add(start);
                map.put(h, entry);
            }
        }
        return -1;
    }

    // 5. LC 1392: Longest Happy Prefix
    public static String longestPrefix(String s) {
        int[] lps = buildLps(s);
        return s.substring(0, lps[s.length() - 1]);
    }

    public static void main(String[] args) {
        System.out.println("strStr('sadbutsad','sad'): " + strStr("sadbutsad", "sad"));
        System.out.println("Repeated('abab'): " + repeatedSubstringPattern("abab"));
        System.out.println("Shortest Pal('aacecaaa'): " + shortestPalindrome("aacecaaa"));
        System.out.println("Longest Dup('banana'): " + longestDupSubstring("banana"));
        System.out.println("Happy Prefix('level'): " + longestPrefix("level"));
    }
}
