package Window_P2_MinimumWindowSubstring;

/**
 * LeetCode 76: Minimum Window Substring
 *
 * Given two strings s and t, return the minimum window substring of s such that every
 * character in t (including duplicates) is included in the window, or "" if none exists.
 *
 * Time Complexity: O(|S| + |T|)
 * Space Complexity: O(|T|) / O(1) for fixed ASCII
 */
public class Window_P2_MinimumWindowSubstring {

    public String minWindow(String s, String t) {
        if (s == null || t == null || t.isEmpty() || s.length() < t.length()) {
            return "";
        }
        return minWindowAscii(s, t);
    }

    public String minWindowAscii(String s, String t) {
        return "";
    }
}
