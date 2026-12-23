package Parser_P3_DecodeString;

import java.util.*;

/**
 * LeetCode 394: Decode String
 * Expand nested k[encoded_string] patterns cleanly into the full decoded string.
 */
public class Parser_P3_DecodeString {

    /**
     * Approach 1: Dual Count-Stack and Prefix StringBuilder-Stack.
     * Time Complexity: O(OutputLength), Space Complexity: O(NestingDepth + OutputLength).
     */
    public String decodeString(String s) {
        if (s == null || s.isEmpty()) return "";
        Deque<Integer> countStack = new ArrayDeque<>();
        Deque<StringBuilder> strStack = new ArrayDeque<>();
        StringBuilder current = new StringBuilder();
        int k = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                k = k * 10 + (c - '0');
            } else if (c == '[') {
                countStack.push(k);
                strStack.push(current);
                current = new StringBuilder();
                k = 0;
            } else if (c == ']') {
                int repeat = countStack.pop();
                StringBuilder decoded = strStack.pop();
                for (int r = 0; r < repeat; r++) {
                    decoded.append(current);
                }
                current = decoded;
            } else {
                current.append(c);
            }
        }
        return current.toString();
    }
}
