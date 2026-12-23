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
            // Flush trailing number at i == n - 1 even when the expression ends with whitespace
            if ((!Character.isDigit(c) && c != ' ') || i == n - 1) {
                if (prevOp == '+') {
                    result += lastTerm;
                    lastTerm = currentNum;
                } else if (prevOp == '-') {
                    result += lastTerm;
                    lastTerm = -currentNum;
                } else if (prevOp == '*') {
                    // Higher precedence '*' binds directly to `lastTerm` without flushing to `result`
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

    /**
     * Approach 3: General Unified Basic Calculator III Supporting '+', '-', '*', '/', and '()'.
     */
    public int calculateWithParentheses(String s) {
        return evalExpr(s, new int[]{0});
    }

    private int evalExpr(String s, int[] idx) {
        int total = 0, lastTerm = 0, num = 0;
        char prevOp = '+';
        while (idx[0] < s.length()) {
            char c = s.charAt(idx[0]++);
            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            } else if (c == '(') {
                num = evalExpr(s, idx);
            }
            if ((!Character.isDigit(c) && c != ' ' && c != '(') || idx[0] == s.length()) {
                if (prevOp == '+') {
                    total += lastTerm;
                    lastTerm = num;
                } else if (prevOp == '-') {
                    total += lastTerm;
                    lastTerm = -num;
                } else if (prevOp == '*') {
                    lastTerm *= num;
                } else if (prevOp == '/') {
                    lastTerm /= num;
                }
                if (c == ')') break;
                prevOp = c;
                num = 0;
            }
        }
        return total + lastTerm;
    }

    /**
     * Helper: Count total binary arithmetic operators present in expression string.
     */
    public int countOperators(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '+' || c == '-' || c == '*' || c == '/') count++;
        }
        return count;
    }

    public static void main(String[] args) {
        Parser_P2_BasicCalculatorII solver = new Parser_P2_BasicCalculatorII();
        System.out.println("O(1) Space ('3+2*2'): " + solver.calculate("3+2*2"));
        System.out.println("Stack (' 3+5 / 2 '): " + solver.calculateStack(" 3+5 / 2 "));
        System.out.println("Unified Calc III ('2*(5+5*2)/3+(6/2+8)'): "
                + solver.calculateWithParentheses("2*(5+5*2)/3+(6/2+8)"));
        System.out.println("Operators count ('3+2*2'): " + solver.countOperators("3+2*2"));
    }
}
