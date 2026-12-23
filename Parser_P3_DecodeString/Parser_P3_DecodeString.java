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
                // Save outer prefix and multiplier before clearing workspace for nested '[...]'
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

    /**
     * Approach 2: Recursive Descent Bracket Decoder Using Shared Cursor.
     * Time Complexity: O(OutputLength), Space Complexity: O(NestingDepth + OutputLength).
     */
    public String decodeStringRecursive(String s) {
        return decodeHelper(s, new int[]{0}).toString();
    }

    private StringBuilder decodeHelper(String s, int[] idx) {
        StringBuilder sb = new StringBuilder();
        int count = 0;

        while (idx[0] < s.length()) {
            char c = s.charAt(idx[0]++);
            if (Character.isDigit(c)) {
                count = count * 10 + (c - '0');
            } else if (c == '[') {
                StringBuilder inner = decodeHelper(s, idx);
                while (count > 0) {
                    sb.append(inner);
                    count--;
                }
            } else if (c == ']') {
                break;
            } else {
                sb.append(c);
            }
        }
        return sb;
    }

    /**
     * Approach 3: O(N)-Time Decoded Length Estimator Without String Allocation (LC 880 Style).
     * Computes exact final expanded character length prior to decoding.
     */
    public long computeDecodedLength(String s) {
        Deque<Integer> countStack = new ArrayDeque<>();
        Deque<Long> lenStack = new ArrayDeque<>();
        long curLen = 0;
        int k = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                k = k * 10 + (c - '0');
            } else if (c == '[') {
                countStack.push(k);
                lenStack.push(curLen);
                curLen = 0;
                k = 0;
            } else if (c == ']') {
                int repeat = countStack.pop();
                long prevLen = lenStack.pop();
                // Expanded length multiplies without allocating intermediate character buffers
                curLen = prevLen + (long) repeat * curLen;
            } else {
                curLen++;
            }
        }
        return curLen;
    }

    /**
     * Helper: Find the K-th (0-indexed) character in the decoded output in O(N) scan.
     */
    public String findDecodedAtIndex(String s, int targetIdx) {
        String full = decodeString(s);
        return targetIdx >= 0 && targetIdx < full.length()
                ? String.valueOf(full.charAt(targetIdx))
                : "";
    }

    public static void main(String[] args) {
        Parser_P3_DecodeString solver = new Parser_P3_DecodeString();
        String nested = "3[a2[c]]";
        String multi = "2[abc]3[cd]ef";
        System.out.println("Stack ('3[a2[c]]'): " + solver.decodeString(nested));
        System.out.println("Recursive ('2[abc]3[cd]ef'): "
                + solver.decodeStringRecursive(multi));
        System.out.println("Predicted Length ('3[a2[c]]'): "
                + solver.computeDecodedLength(nested));
        System.out.println("Char at index 4: " + solver.findDecodedAtIndex(nested, 4));
    }
}
