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

    public NestedInteger deserialize(String s) {
        if (s == null || s.isEmpty()) return new NestedInteger();
        if (s.charAt(0) != '[') {
            return new NestedInteger(Integer.parseInt(s));
        }
        return new NestedInteger();
    }
}
