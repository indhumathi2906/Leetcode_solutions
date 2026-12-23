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
                // Pop order reverses push order: multiply inner value by saved outer sign, then add outer sum
                result *= stack.pop();
                result += stack.pop();
            }
        }
        return result + sign * num;
    }

    /**
     * Approach 2: Recursive Descent Cursor Parser.
     * Naturally tracks nested parentheses via JVM call stack without explicit stack pushes.
     */
    public int calculateRecursive(String s) {
        int[] index = {0};
        return evalScope(s, index);
    }

    private int evalScope(String s, int[] idx) {
        int sum = 0;
        int num = 0;
        int sign = 1;

        while (idx[0] < s.length()) {
            char c = s.charAt(idx[0]++);
            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            } else if (c == '+') {
                sum += sign * num;
                num = 0;
                sign = 1;
            } else if (c == '-') {
                sum += sign * num;
                num = 0;
                sign = -1;
            } else if (c == '(') {
                num = evalScope(s, idx);
            } else if (c == ')') {
                break;
            }
        }
        return sum + sign * num;
    }

    /**
     * Approach 3: Flattened Sign-Propagation Stack (Distributes Outer '-' Across Inner Signs).
     */
    public int calculateSignFlipStack(String s) {
        Deque<Integer> signStack = new ArrayDeque<>();
        signStack.push(1);
        int localSign = 1;
        int total = 0;
        int i = 0;

        while (i < s.length()) {
            char c = s.charAt(i);
            if (c == ' ') {
                i++;
            } else if (c == '+') {
                localSign = signStack.peek();
                i++;
            } else if (c == '-') {
                // Effective sign flips relative to enclosing parenthesis sign on the stack top
                localSign = -signStack.peek();
                i++;
            } else if (c == '(') {
                signStack.push(localSign);
                i++;
            } else if (c == ')') {
                signStack.pop();
                i++;
            } else {
                long num = 0;
                while (i < s.length() && Character.isDigit(s.charAt(i))) {
                    num = num * 10 + (s.charAt(i) - '0');
                    i++;
                }
                total += (int) (localSign * num);
            }
        }
        return total;
    }

    /**
     * Helper: Measure maximum parenthesis nesting depth of the expression.
     */
    public int maxParenthesisDepth(String s) {
        int depth = 0, maxDepth = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                depth++;
                maxDepth = Math.max(maxDepth, depth);
            } else if (c == ')') {
                depth--;
            }
        }
        return maxDepth;
    }

    public static void main(String[] args) {
        Parser_P1_BasicCalculator solver = new Parser_P1_BasicCalculator();
        String expr = "(1+(4+5+2)-3)+(6+8)";
        String unary = "-(3 + (4 - 5))";
        System.out.println("Stack Eval: " + solver.calculate(expr));
        System.out.println("Recursive Descent: " + solver.calculateRecursive(expr));
        System.out.println("Sign-Flip Unary: " + solver.calculateSignFlipStack(unary));
        System.out.println("Max Depth: " + solver.maxParenthesisDepth(expr));
    }
}
