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
        int[] need = new int[128];
        for (int i = 0; i < t.length(); i++) {
            need[t.charAt(i)]++;
        }

        int missing = t.length();
        int left = 0;
        int bestStart = 0;
        int bestLen = Integer.MAX_VALUE;

        for (int right = 0; right < s.length(); right++) {
            char rChar = s.charAt(right);
            if (need[rChar] > 0) {
                missing--;
            }
            need[rChar]--;

            while (missing == 0) {
                if (right - left + 1 < bestLen) {
                    bestLen = right - left + 1;
                    bestStart = left;
                }
                char lChar = s.charAt(left);
                need[lChar]++;
                if (need[lChar] > 0) {
                    missing++;
                }
                left++;
            }
        }
        return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLen);
    }
}
