package Parser_P5_MiniParser;

import java.util.*;

/**
 * LeetCode 385: Mini Parser (Nested Integer List Deserializer)
 * Deserialize a string representation like "[123,[456,[789]]]" into a NestedInteger object.
 */
public class Parser_P5_MiniParser {

    public static class NestedInteger {
        private Integer singleValue;
        private List<NestedInteger> list;

        public NestedInteger() {
            this.list = new ArrayList<>();
        }

        public NestedInteger(int value) {
            this.singleValue = value;
        }

        public boolean isInteger() {
            return singleValue != null;
        }

        public Integer getInteger() {
            return singleValue;
        }

        public void add(NestedInteger ni) {
            if (this.list == null) this.list = new ArrayList<>();
            this.list.add(ni);
        }

        public List<NestedInteger> getList() {
            return list;
        }
    }

    /**
     * Approach 1: Iterative Bracket-Stack Deserializer.
     * Time Complexity: O(N), Space Complexity: O(NestingDepth).
     */
    public NestedInteger deserialize(String s) {
        if (s == null || s.isEmpty()) return new NestedInteger();
        if (s.charAt(0) != '[') {
            return new NestedInteger(Integer.parseInt(s));
        }

        Deque<NestedInteger> stack = new ArrayDeque<>();
        NestedInteger current = null;
        int numStart = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '[') {
                if (current != null) stack.push(current);
                current = new NestedInteger();
                numStart = i + 1;
            } else if (c == ']' || c == ',') {
                // Guard i > numStart ignores empty slots after ']' or consecutive brackets '[]'
                if (i > numStart) {
                    int val = Integer.parseInt(s.substring(numStart, i));
                    current.add(new NestedInteger(val));
                }
                numStart = i + 1;
                // On closing bracket, attach finished nested list to its enclosing parent scope
                if (c == ']' && !stack.isEmpty()) {
                    NestedInteger parent = stack.pop();
                    parent.add(current);
                    current = parent;
                }
            }
        }
        return current;
    }

    /**
     * Approach 2: Recursive Descent Parser With Shared Index Cursor.
     * Handles arbitrary signed integers and empty nested lists "[[],[]]".
     */
    public NestedInteger deserializeRecursive(String s) {
        if (s == null || s.isEmpty()) return new NestedInteger();
        return parseNode(s, new int[]{0});
    }

    private NestedInteger parseNode(String s, int[] idx) {
        if (s.charAt(idx[0]) != '[') {
            int start = idx[0];
            if (s.charAt(idx[0]) == '-') idx[0]++;
            while (idx[0] < s.length() && Character.isDigit(s.charAt(idx[0]))) idx[0]++;
            return new NestedInteger(Integer.parseInt(s.substring(start, idx[0])));
        }
        idx[0]++; // consume '['
        NestedInteger node = new NestedInteger();
        while (idx[0] < s.length() && s.charAt(idx[0]) != ']') {
            if (s.charAt(idx[0]) == ',') {
                idx[0]++;
            } else {
                node.add(parseNode(s, idx));
            }
        }
        idx[0]++; // consume ']'
        return node;
    }

    /**
     * Helper: Serialize a NestedInteger hierarchy back into canonical JSON-like bracket text.
     */
    public String serialize(NestedInteger ni) {
        if (ni == null) return "";
        if (ni.isInteger()) return String.valueOf(ni.getInteger());
        StringBuilder sb = new StringBuilder("[");
        List<NestedInteger> items = ni.getList();
        for (int i = 0; i < items.size(); i++) {
            if (i > 0) sb.append(',');
            sb.append(serialize(items.get(i)));
        }
        sb.append(']');
        return sb.toString();
    }

    /**
     * Helper: Compute depth-weighted integer sum across nested layers (LC 339 style).
     */
    public int depthSum(NestedInteger ni) {
        return depthSumDfs(ni, ni.isInteger() ? 1 : 0);
    }

    private int depthSumDfs(NestedInteger ni, int depth) {
        if (ni.isInteger()) return ni.getInteger() * depth;
        int sum = 0;
        for (NestedInteger child : ni.getList()) {
            sum += depthSumDfs(child, depth + 1);
        }
        return sum;
    }

    public static void main(String[] args) {
        Parser_P5_MiniParser solver = new Parser_P5_MiniParser();
        String input = "[123,[456,[789,-12]]]";
        NestedInteger stackTree = solver.deserialize(input);
        NestedInteger recTree = solver.deserializeRecursive(input);
        System.out.println("Stack Roundtrip: " + solver.serialize(stackTree));
        System.out.println("Recursive Roundtrip: " + solver.serialize(recTree));
        System.out.println("Depth-Weighted Sum: " + solver.depthSum(stackTree));
    }
}
