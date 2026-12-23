package Parser_P1_BasicCalculator;

import java.util.*;

/**
 * LeetCode 224: Basic Calculator
 * Evaluate a valid mathematical expression string containing '+', '-', '(', ')',
 * spaces, and non-negative integers (including unary minus).
 */
public class Parser_P1_BasicCalculator {

    /**
     * Approach 1: Iterative Parenthesis Result & Sign Stack.
     * Evaluates each nested scope cleanly with O(N) single pass.
     * Time Complexity: O(N), Space Complexity: O(Depth).
     */
    public int calculate(String s) {
        if (s == null || s.isEmpty()) return 0;
        Deque<Integer> stack = new ArrayDeque<>();
        int result = 0;
        int num = 0;
        int sign = 1;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            } else if (c == '+') {
                result += sign * num;
                num = 0;
                sign = 1;
            } else if (c == '-') {
                result += sign * num;
                num = 0;
                sign = -1;
            } else if (c == '(') {
                stack.push(result);
                stack.push(sign);
                result = 0;
                sign = 1;
            } else if (c == ')') {
                result += sign * num;
                num = 0;
                result *= stack.pop();
                result += stack.pop();
            }
        }
        return result + sign * num;
    }
}
