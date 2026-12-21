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

    public boolean insert(int val) {
        return false;
    }

    public boolean remove(int val) {
        return false;
    }

    public int getRandom() {
        return values.get(random.nextInt(values.size()));
    }
}
