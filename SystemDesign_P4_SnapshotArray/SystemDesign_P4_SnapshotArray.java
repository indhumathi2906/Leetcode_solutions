package SystemDesign_P4_SnapshotArray;

import java.util.*;

/**
 * LeetCode 1146: Snapshot Array
 * Support O(1) snap(), O(1) amortized set(index, val), and O(log S) get(index, snapId).
 */
public class SystemDesign_P4_SnapshotArray {

    private final List<int[]>[] history;
    private int currentSnapId = 0;

    @SuppressWarnings("unchecked")
    public SystemDesign_P4_SnapshotArray(int length) {
        this.history = new List[length];
        for (int i = 0; i < length; i++) {
            history[i] = new ArrayList<>();
            history[i].add(new int[]{0, 0});
        }
    }

    public void set(int index, int val) {
    }

    public int snap() {
        return currentSnapId++;
    }

    public int get(int index, int snapId) {
        return 0;
    }
}
