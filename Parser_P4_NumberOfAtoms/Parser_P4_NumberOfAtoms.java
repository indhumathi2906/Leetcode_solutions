package Parser_P4_NumberOfAtoms;

import java.util.*;

/**
 * LeetCode 726: Number of Atoms
 * Parse a nested chemical formula such as "K4(ON(SO3)2)2" and return atom counts
 * sorted alphabetically by element name.
 */
public class Parser_P4_NumberOfAtoms {

    private String formatSortedAtoms(Map<String, Integer> counts) {
        TreeMap<String, Integer> sorted = new TreeMap<>(counts);
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Integer> entry : sorted.entrySet()) {
            sb.append(entry.getKey());
            if (entry.getValue() > 1) {
                sb.append(entry.getValue());
            }
        }
        return sb.toString();
    }

    /**
     * Approach 1: Nested Scope Map Stack.
     * Pushes a fresh scope map on '(' and scales popped entries into parent map on ')'.
     * Time Complexity: O(N^2) worst case (or O(N log A + D * A)), Space Complexity: O(N).
     */
    public String countOfAtoms(String formula) {
        if (formula == null || formula.isEmpty()) return "";
        Deque<Map<String, Integer>> stack = new ArrayDeque<>();
        stack.push(new HashMap<>());

        int n = formula.length();
        int i = 0;
        while (i < n) {
            char c = formula.charAt(i);
            if (c == '(') {
                stack.push(new HashMap<>());
                i++;
            } else if (c == ')') {
                Map<String, Integer> group = stack.pop();
                i++;
                int start = i;
                while (i < n && Character.isDigit(formula.charAt(i))) i++;
                int mult = start < i ? Integer.parseInt(formula.substring(start, i)) : 1;

                Map<String, Integer> parent = stack.peek();
                for (Map.Entry<String, Integer> e : group.entrySet()) {
                    parent.merge(e.getKey(), e.getValue() * mult, Integer::sum);
                }
            } else {
                int nameStart = i++;
                while (i < n && Character.isLowerCase(formula.charAt(i))) i++;
                String atom = formula.substring(nameStart, i);

                int numStart = i;
                while (i < n && Character.isDigit(formula.charAt(i))) i++;
                int count = numStart < i ? Integer.parseInt(formula.substring(numStart, i)) : 1;
                stack.peek().merge(atom, count, Integer::sum);
            }
        }
        return formatSortedAtoms(stack.pop());
    }

    /**
     * Approach 2: Right-to-Left Running Multiplier Stack Scan (Strictly O(N + A log A)).
     * Multiplies counts in a single pass without repeatedly copying maps across nested parens.
     */
    public String countOfAtomsBackwardScan(String formula) {
        if (formula == null || formula.isEmpty()) return "";
        int n = formula.length();
        Map<String, Integer> totals = new HashMap<>();
        Deque<Integer> multipliers = new ArrayDeque<>();
        int runningMult = 1;
        int curCount = 0;
        int tenPow = 1;
        StringBuilder atomRev = new StringBuilder();

        for (int i = n - 1; i >= 0; i--) {
            char c = formula.charAt(i);
            if (Character.isDigit(c)) {
                curCount += (c - '0') * tenPow;
                tenPow *= 10;
            } else if (c == ')') {
                int factor = curCount == 0 ? 1 : curCount;
                multipliers.push(factor);
                runningMult *= factor;
                curCount = 0;
                tenPow = 1;
            } else if (c == '(') {
                runningMult /= multipliers.pop();
            } else if (Character.isLowerCase(c)) {
                atomRev.append(c);
            } else {
                atomRev.append(c);
                String atom = atomRev.reverse().toString();
                atomRev.setLength(0);
                int qty = (curCount == 0 ? 1 : curCount) * runningMult;
                totals.merge(atom, qty, Integer::sum);
                curCount = 0;
                tenPow = 1;
            }
        }
        return formatSortedAtoms(totals);
    }
}
