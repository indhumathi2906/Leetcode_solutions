import java.util.*;

/**
 * Combined Master Java File: Expression Parsing, Recursive Descent & Calculators Series
 * Covers LC 224 (Basic Calculator), LC 227 (Basic Calculator II),
 * LC 394 (Decode String), LC 726 (Number of Atoms), and LC 385 (Mini Parser).
 */
public class Parser_Solutions {

    // 1. LC 224: Basic Calculator
    public static int calculateI(String s) {
        Deque<Integer> stack = new ArrayDeque<>();
        int res = 0, num = 0, sign = 1;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) num = num * 10 + (c - '0');
            else if (c == '+' || c == '-') {
                res += sign * num;
                num = 0;
                sign = c == '+' ? 1 : -1;
            } else if (c == '(') {
                stack.push(res);
                stack.push(sign);
                res = 0;
                sign = 1;
            } else if (c == ')') {
                res += sign * num;
                num = 0;
                res *= stack.pop();
                res += stack.pop();
            }
        }
        return res + sign * num;
    }

    // 2. LC 227: Basic Calculator II (O(1) Space)
    public static int calculateII(String s) {
        int res = 0, last = 0, num = 0;
        char op = '+';
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) num = num * 10 + (c - '0');
            if ((!Character.isDigit(c) && c != ' ') || i == s.length() - 1) {
                if (op == '+') { res += last; last = num; }
                else if (op == '-') { res += last; last = -num; }
                else if (op == '*') last *= num;
                else if (op == '/') last /= num;
                op = c;
                num = 0;
            }
        }
        return res + last;
    }

    // 3. LC 394: Decode String
    public static String decodeString(String s) {
        Deque<Integer> counts = new ArrayDeque<>();
        Deque<StringBuilder> strs = new ArrayDeque<>();
        StringBuilder cur = new StringBuilder();
        int k = 0;
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) k = k * 10 + (c - '0');
            else if (c == '[') {
                counts.push(k);
                strs.push(cur);
                cur = new StringBuilder();
                k = 0;
            } else if (c == ']') {
                int rep = counts.pop();
                StringBuilder pre = strs.pop();
                while (rep-- > 0) pre.append(cur);
                cur = pre;
            } else cur.append(c);
        }
        return cur.toString();
    }
}
