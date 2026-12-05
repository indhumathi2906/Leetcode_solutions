package Window_P2_MinimumWindowSubstring;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

    // Approach 1: Positive need[c] denotes remaining deficit; non-target chars remain <= 0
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

            // Contract left boundary while window still satisfies every character in t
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

    // Approach 2: Filtered index list skips irrelevant characters when |S| >> |T|
    public String minWindowFiltered(String s, String t) {
        Map<Character, Integer> targetFreq = new HashMap<>();
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            targetFreq.put(c, targetFreq.getOrDefault(c, 0) + 1);
        }

        List<Integer> relevantIndices = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            if (targetFreq.containsKey(s.charAt(i))) {
                relevantIndices.add(i);
            }
        }

        Map<Character, Integer> windowFreq = new HashMap<>();
        int required = targetFreq.size();
        int formed = 0;
        int left = 0;
        int bestStart = 0;
        int bestLen = Integer.MAX_VALUE;

        for (int right = 0; right < relevantIndices.size(); right++) {
            int endIdx = relevantIndices.get(right);
            char c = s.charAt(endIdx);
            windowFreq.put(c, windowFreq.getOrDefault(c, 0) + 1);
            if (windowFreq.get(c).intValue() == targetFreq.get(c).intValue()) {
                formed++;
            }

            while (left <= right && formed == required) {
                int startIdx = relevantIndices.get(left);
                if (endIdx - startIdx + 1 < bestLen) {
                    bestLen = endIdx - startIdx + 1;
                    bestStart = startIdx;
                }
                char leftChar = s.charAt(startIdx);
                windowFreq.put(leftChar, windowFreq.get(leftChar) - 1);
                if (windowFreq.get(leftChar) < targetFreq.get(leftChar)) {
                    formed--;
                }
                left++;
            }
        }
        return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLen);
    }

    public boolean containsExactPermutation(String s, String t) {
        if (s.length() < t.length()) return false;
        return minWindowAscii(s, t).length() == t.length();
    }

    public static void main(String[] args) {
        Window_P2_MinimumWindowSubstring solver = new Window_P2_MinimumWindowSubstring();
        System.out.println("Test 1 Ascii:    " + solver.minWindowAscii("ADOBECODEBANC", "ABC"));
        System.out.println("Test 1 Filtered: " + solver.minWindowFiltered("ADOBECODEBANC", "ABC"));
        System.out.println("Test 2 Exact:    " + solver.containsExactPermutation("eidbaooo", "ab"));
        System.out.println("Test 3 No Match: '" + solver.minWindow("a", "aa") + "'");
    }
}
