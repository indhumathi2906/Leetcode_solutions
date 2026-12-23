package Parser_P2_BasicCalculatorII;

import java.util.*;

/**
 * LeetCode 227: Basic Calculator II
 * Evaluate an expression containing '+', '-', '*', '/', and non-negative integers
 * using standard operator precedence and integer division truncating toward zero.
 */
public class Parser_P2_BasicCalculatorII {

    /**
     * Approach 1: O(1)-Space `lastTerm` Precedence Accumulator.
     * '+' and '-' commit `lastTerm` into `result`; '*' and '/' update `lastTerm` immediately.
     * Time Complexity: O(N), Space Complexity: O(1).
     */
    public int calculate(String s) {
        if (s == null || s.isEmpty()) return 0;
        int result = 0;
        int lastTerm = 0;
        int currentNum = 0;
        char prevOp = '+';
        int n = s.length();

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                currentNum = currentNum * 10 + (c - '0');
            }
            if ((!Character.isDigit(c) && c != ' ') || i == n - 1) {
                if (prevOp == '+') {
                    result += lastTerm;
                    lastTerm = currentNum;
                } else if (prevOp == '-') {
                    result += lastTerm;
                    lastTerm = -currentNum;
                } else if (prevOp == '*') {
                    lastTerm *= currentNum;
                } else if (prevOp == '/') {
                    lastTerm /= currentNum;
                }
                prevOp = c;
                currentNum = 0;
            }
        }
        return result + lastTerm;
    }

    /**
     * Approach 2: Explicit Operator-Deferred Stack Evaluation.
     * Time Complexity: O(N), Space Complexity: O(N).
     */
    public int calculateStack(String s) {
        if (s == null || s.isEmpty()) return 0;
        Deque<Integer> stack = new ArrayDeque<>();
        int num = 0;
        char op = '+';
        int n = s.length();

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            }
            if ((!Character.isDigit(c) && c != ' ') || i == n - 1) {
                if (op == '+') stack.push(num);
                else if (op == '-') stack.push(-num);
                else if (op == '*') stack.push(stack.pop() * num);
                else if (op == '/') stack.push(stack.pop() / num);
                op = c;
                num = 0;
            }
        }
        int total = 0;
        while (!stack.isEmpty()) total += stack.pop();
        return total;
    }
}
