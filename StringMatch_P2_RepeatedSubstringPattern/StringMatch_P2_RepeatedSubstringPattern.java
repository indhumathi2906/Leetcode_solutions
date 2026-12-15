package StringMatch_P2_RepeatedSubstringPattern;

/**
 * LeetCode 459: Repeated Substring Pattern
 * Determine whether string s can be formed by repeating one of its proper substrings.
 */
public class StringMatch_P2_RepeatedSubstringPattern {

    /**
     * Approach 1: KMP LPS Period Divisibility Check.
     * Smallest candidate period is len = n - lps[n - 1]; valid iff lps[n - 1] > 0 and n % len == 0.
     * Time Complexity: O(N), Space Complexity: O(N).
     */
    public boolean repeatedSubstringPattern(String s) {
        if (s == null || s.length() <= 1) return false;
        int n = s.length();
        int[] lps = new int[n];
        int len = 0;
        for (int i = 1; i < n; ) {
            if (s.charAt(i) == s.charAt(len)) {
                lps[i++] = ++len;
            } else if (len > 0) {
                len = lps[len - 1];
            } else {
                lps[i++] = 0;
            }
        }
        int longestBorder = lps[n - 1];
        // Period length equals string length minus longest proper border
        int period = n - longestBorder;
        return longestBorder > 0 && n % period == 0;
    }

    /**
     * Approach 2: Doubled-String Rotation Property ((s + s).substring(1, 2n - 1) contains s).
     * Time Complexity: O(N) with KMP / O(N^2) worst case with naive indexOf.
     */
    public boolean repeatedSubstringRotation(String s) {
        if (s == null || s.length() <= 1) return false;
        String doubled = s + s;
        String trimmed = doubled.substring(1, doubled.length() - 1);
        return trimmed.contains(s);
    }

    /**
     * Approach 3: Divisor Period Brute Verification (Largest Proper Divisor First).
     * Often breaks early without allocating an LPS array.
     */
    public boolean repeatedSubstringDivisors(String s) {
        if (s == null || s.length() <= 1) return false;
        int n = s.length();
        for (int len = n / 2; len >= 1; len--) {
            if (n % len != 0) continue;
            if (matchesPeriod(s, len)) {
                return true;
            }
        }
        return false;
    }

    private boolean matchesPeriod(String s, int period) {
        int n = s.length();
        for (int i = period; i < n; i++) {
            // Periodic string satisfies s[i] == s[i - period] across all positions
            if (s.charAt(i) != s.charAt(i - period)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Helper: Return the primitive repeating unit of s (or s itself if non-periodic).
     */
    public String findPrimitiveUnit(String s) {
        if (!repeatedSubstringPattern(s)) return s;
        int n = s.length();
        int[] lps = new int[n];
        for (int i = 1, len = 0; i < n; ) {
            if (s.charAt(i) == s.charAt(len)) lps[i++] = ++len;
            else if (len > 0) len = lps[len - 1];
            else lps[i++] = 0;
        }
        int period = n - lps[n - 1];
        return s.substring(0, period);
    }

    public static void main(String[] args) {
        StringMatch_P2_RepeatedSubstringPattern solver =
                new StringMatch_P2_RepeatedSubstringPattern();
        String[] samples = {"abab", "aba", "abcabcabcabc", "aabaaba"};
        for (String sample : samples) {
            System.out.println(sample + " -> KMP: " + solver.repeatedSubstringPattern(sample)
                    + ", Rotation: " + solver.repeatedSubstringRotation(sample)
                    + ", Divisors: " + solver.repeatedSubstringDivisors(sample)
                    + ", Unit: " + solver.findPrimitiveUnit(sample));
        }
    }
}
