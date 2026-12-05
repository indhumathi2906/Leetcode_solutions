package Window_P1_LongestSubstringWithoutRepeating;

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

    public int lengthOfLongestSubstringMap(String s) {
        return 0;
    }
}
