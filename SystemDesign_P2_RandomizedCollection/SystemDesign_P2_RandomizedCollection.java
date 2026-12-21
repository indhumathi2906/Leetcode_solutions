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
        lastIndices.add(removeIdx);
        lastIndices.remove(lastIdx);

        values.remove(lastIdx);
        return true;
    }

    public int getRandom() {
        return values.get(random.nextInt(values.size()));
    }
}
