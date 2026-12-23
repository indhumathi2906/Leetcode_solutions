package Parser_P1_BasicCalculator;

import java.util.*;

/**
 * LeetCode 224: Basic Calculator
 * Evaluate a valid mathematical expression string containing '+', '-', '(', ')',
 * spaces, and non-negative integers (including unary minus).
 */
public class Parser_P1_BasicCalculator {

    public int calculate(String s) {
        if (s == null || s.isEmpty()) return 0;
        Deque<Integer> stack = new ArrayDeque<>();
        int result = 0;
        int sign = 1;
        return result * sign + (stack.isEmpty() ? 0 : stack.pop());
    }
}
