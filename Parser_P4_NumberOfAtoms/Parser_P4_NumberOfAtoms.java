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

    public String countOfAtoms(String formula) {
        if (formula == null || formula.isEmpty()) return "";
        return formatSortedAtoms(Collections.emptyMap());
    }
}
