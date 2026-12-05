package Window_P1_LongestSubstringWithoutRepeating;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * LeetCode 3: Longest Substring Without Repeating Characters
 *
 * Given a string s, find the length of the longest substring without repeating characters.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(min(N, Alphabet))
 */
public class Window_P1_LongestSubstringWithoutRepeating {

    public int lengthOfLongestSubstring(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }
        return lengthOfLongestSubstringMap(s);
    }

    // Approach 1: Jump left pointer past duplicate index while keeping left monotonic
    public int lengthOfLongestSubstringMap(String s) {
        Map<Character, Integer> lastSeen = new HashMap<>();
        int maxLen = 0;
        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            if (lastSeen.containsKey(ch)) {
                // Never move left backward when encountering stale characters before current window
                left = Math.max(left, lastSeen.get(ch) + 1);
            }
            lastSeen.put(ch, right);
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }

    // Approach 2: Fixed 128-slot ASCII table eliminates autoboxing overhead
    public int lengthOfLongestSubstringAscii(String s) {
        if (s == null || s.isEmpty()) return 0;
        int[] lastIndex = new int[128];
        Arrays.fill(lastIndex, -1);

        int maxLen = 0;
        int left = 0;
        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            if (lastIndex[ch] >= left) {
                left = lastIndex[ch] + 1;
            }
            lastIndex[ch] = right;
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }

    // Approach 3: Classic two-pointer shrink loop maintains active window membership in a Set
    public int lengthOfLongestSubstringSet(String s) {
        if (s == null || s.isEmpty()) return 0;
        Set<Character> window = new HashSet<>();
        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            while (window.contains(ch)) {
                window.remove(s.charAt(left));
                left++;
            }
            window.add(ch);
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }

    public static void main(String[] args) {
        Window_P1_LongestSubstringWithoutRepeating solver = new Window_P1_LongestSubstringWithoutRepeating();
        System.out.println("Test 1 Map 'abcabcbb': " + solver.lengthOfLongestSubstringMap("abcabcbb"));
        System.out.println("Test 2 Ascii 'bbbbb':  " + solver.lengthOfLongestSubstringAscii("bbbbb"));
        System.out.println("Test 3 Set 'pwwkew':   " + solver.lengthOfLongestSubstringSet("pwwkew"));
        System.out.println("Test 4 Empty:          " + solver.lengthOfLongestSubstring(""));
    }
}
