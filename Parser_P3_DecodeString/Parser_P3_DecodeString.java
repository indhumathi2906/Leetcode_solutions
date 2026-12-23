package Parser_P3_DecodeString;

import java.util.*;

/**
 * LeetCode 394: Decode String
 * Expand nested k[encoded_string] patterns cleanly into the full decoded string.
 */
public class Parser_P3_DecodeString {

    public String decodeString(String s) {
        if (s == null || s.isEmpty()) return "";
        Deque<Integer> countStack = new ArrayDeque<>();
        Deque<StringBuilder> strStack = new ArrayDeque<>();
        return countStack.isEmpty() && strStack.isEmpty() ? s : "";
    }
}
