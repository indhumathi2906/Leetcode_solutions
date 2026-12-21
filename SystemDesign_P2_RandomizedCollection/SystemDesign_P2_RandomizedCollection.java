package SystemDesign_P2_RandomizedCollection;

import java.util.*;

/**
 * LeetCode 381: Insert Delete GetRandom O(1) - Duplicates allowed
 * Support O(1) average time insert, remove, and uniform random sampling with duplicates.
 */
public class SystemDesign_P2_RandomizedCollection {

    private final List<Integer> values = new ArrayList<>();
    private final Map<Integer, Set<Integer>> indexMap = new HashMap<>();
    private final Random random = new Random();

    public SystemDesign_P2_RandomizedCollection() {
    }

    /**
     * Approach 1: ArrayList Swap-with-Last + HashMap<Value, LinkedHashSet<Indices>>.
     * Average Time: O(1) for insert, remove, and getRandom.
     */
    public boolean insert(int val) {
        Set<Integer> indices = indexMap.computeIfAbsent(val, k -> new LinkedHashSet<>());
        // Return true strictly on the first occurrence of val in the multiset
        boolean notPresent = indices.isEmpty();
        indices.add(values.size());
        values.add(val);
        return notPresent;
    }

    public boolean remove(int val) {
        Set<Integer> indices = indexMap.get(val);
        if (indices == null || indices.isEmpty()) {
            return false;
        }
        int removeIdx = indices.iterator().next();
        indices.remove(removeIdx);

        int lastIdx = values.size() - 1;
        int lastVal = values.get(lastIdx);
        values.set(removeIdx, lastVal);

        Set<Integer> lastIndices = indexMap.get(lastVal);
        // Add removeIdx before removing lastIdx so removing an item already at lastIdx stays valid
        lastIndices.add(removeIdx);
        lastIndices.remove(lastIdx);

        values.remove(lastIdx);
        return true;
    }

    public int getRandom() {
        return values.get(random.nextInt(values.size()));
    }

    /**
     * Approach 2: Unique-Only RandomizedSet (LeetCode 380 Specialization in O(1)).
     */
    public static class UniqueRandomizedSet {
        private final List<Integer> list = new ArrayList<>();
        private final Map<Integer, Integer> pos = new HashMap<>();
        private final Random rand = new Random();

        public boolean insert(int val) {
            if (pos.containsKey(val)) return false;
            pos.put(val, list.size());
            list.add(val);
            return true;
        }

        public boolean remove(int val) {
            Integer idx = pos.remove(val);
            if (idx == null) return false;
            int last = list.remove(list.size() - 1);
            if (idx < list.size()) {
                list.set(idx, last);
                pos.put(last, idx);
            }
            return true;
        }

        public int getRandom() {
            return list.get(rand.nextInt(list.size()));
        }
    }

    /**
     * Helper: Return multiplicity count of `val` currently stored in the collection.
     */
    public int countOf(int val) {
        Set<Integer> indices = indexMap.get(val);
        return indices == null ? 0 : indices.size();
    }

    /**
     * Helper: Verify invariant consistency between `values` list and `indexMap`.
     */
    public boolean verifyIndexIntegrity() {
        for (int i = 0; i < values.size(); i++) {
            Set<Integer> idxs = indexMap.get(values.get(i));
            if (idxs == null || !idxs.contains(i)) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        SystemDesign_P2_RandomizedCollection col = new SystemDesign_P2_RandomizedCollection();
        System.out.println("insert(1): " + col.insert(1));
        System.out.println("insert(1): " + col.insert(1));
        System.out.println("insert(2): " + col.insert(2));
        System.out.println("countOf(1): " + col.countOf(1)
                + ", random=" + col.getRandom());
        System.out.println("remove(1): " + col.remove(1)
                + ", valid=" + col.verifyIndexIntegrity());
        System.out.println("remove(2): " + col.remove(2)
                + ", valid=" + col.verifyIndexIntegrity());
    }
}
