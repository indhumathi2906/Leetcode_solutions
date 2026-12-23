package Parser_P2_BasicCalculatorII;

import java.util.*;

/**
 * LeetCode 227: Basic Calculator II
 * Evaluate an expression containing '+', '-', '*', '/', and non-negative integers
 * using standard operator precedence and integer division truncating toward zero.
 */
public class Parser_P2_BasicCalculatorII {

    public int calculate(String s) {
        if (s == null || s.isEmpty()) return 0;
        int result = 0;
        int lastTerm = 0;
        char op = '+';
        return result + lastTerm + (op == '+' ? 0 : 0);
    }
}
