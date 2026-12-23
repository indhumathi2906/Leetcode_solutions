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
                // Missing explicit count after ')' or atom defaults implicitly to factor 1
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
                // Uppercase letter completes the reversed multi-letter chemical symbol (e.g. 'gM' -> 'Mg')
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

    /**
     * Approach 3: Recursive Descent Scope Parser.
     */
    public String countOfAtomsRecursive(String formula) {
        int[] idx = {0};
        return formatSortedAtoms(parseScope(formula, idx));
    }

    private Map<String, Integer> parseScope(String s, int[] idx) {
        Map<String, Integer> map = new HashMap<>();
        int n = s.length();
        while (idx[0] < n) {
            char c = s.charAt(idx[0]);
            if (c == '(') {
                idx[0]++;
                Map<String, Integer> inner = parseScope(s, idx);
                int mult = readInt(s, idx);
                for (Map.Entry<String, Integer> e : inner.entrySet()) {
                    map.merge(e.getKey(), e.getValue() * mult, Integer::sum);
                }
            } else if (c == ')') {
                idx[0]++;
                break;
            } else {
                int start = idx[0]++;
                while (idx[0] < n && Character.isLowerCase(s.charAt(idx[0]))) idx[0]++;
                String atom = s.substring(start, idx[0]);
                int qty = readInt(s, idx);
                map.merge(atom, qty, Integer::sum);
            }
        }
        return map;
    }

    private int readInt(String s, int[] idx) {
        int start = idx[0];
        while (idx[0] < s.length() && Character.isDigit(s.charAt(idx[0]))) idx[0]++;
        return start < idx[0] ? Integer.parseInt(s.substring(start, idx[0])) : 1;
    }

    /**
     * Helper: Compute total molecular atom count across all elements in formula.
     */
    public int totalAtomCount(String formula) {
        int[] idx = {0};
        int sum = 0;
        for (int c : parseScope(formula, idx).values()) sum += c;
        return sum;
    }

    public static void main(String[] args) {
        Parser_P4_NumberOfAtoms solver = new Parser_P4_NumberOfAtoms();
        String f = "K4(ON(SO3)2)2";
        System.out.println("Scope Stack: " + solver.countOfAtoms(f));
        System.out.println("Backward Scan O(N): " + solver.countOfAtomsBackwardScan(f));
        System.out.println("Recursive Descent: " + solver.countOfAtomsRecursive(f));
        System.out.println("Total Atoms in K4(ON(SO3)2)2: " + solver.totalAtomCount(f));
    }
}
