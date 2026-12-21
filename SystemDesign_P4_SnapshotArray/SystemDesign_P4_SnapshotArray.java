package SystemDesign_P4_SnapshotArray;

import java.util.*;

/**
 * LeetCode 1146: Snapshot Array
 * Support O(1) snap(), O(1) amortized set(index, val), and O(log S) get(index, snapId).
 */
public class SystemDesign_P4_SnapshotArray {

    // Each element stores monotonic {snapId, value} mutation pairs
    private final List<int[]>[] history;
    private int currentSnapId = 0;

    /**
     * Approach 1: Per-Index Append-Only Version History + Binary Search.
     * In-place overwrites repeated sets within the same snap epoch.
     * Time: set O(1), snap O(1), get O(log S). Space: O(length + sets).
     */
    @SuppressWarnings("unchecked")
    public SystemDesign_P4_SnapshotArray(int length) {
        this.history = new List[length];
        for (int i = 0; i < length; i++) {
            history[i] = new ArrayList<>();
            // Seed snap 0 with default value 0 so binary search always has a valid floor
            history[i].add(new int[]{0, 0});
        }
    }

    public void set(int index, int val) {
        List<int[]> versions = history[index];
        int[] latest = versions.get(versions.size() - 1);
        // Coalesce multiple updates within the same active snapshot epoch in O(1)
        if (latest[0] == currentSnapId) {
            latest[1] = val;
        } else {
            versions.add(new int[]{currentSnapId, val});
        }
    }

    public int snap() {
        return currentSnapId++;
    }

    public int get(int index, int snapId) {
        List<int[]> versions = history[index];
        int lo = 0;
        int hi = versions.size() - 1;
        while (lo < hi) {
            int mid = lo + (hi - lo + 1) / 2;
            if (versions.get(mid)[0] <= snapId) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return versions.get(lo)[1];
    }

    /**
     * Approach 2: TreeMap Version History Implementation.
     * Concise floorEntry lookup with balanced tree storage per modified index.
     */
    public static class TreeMapSnapshotArray {
        private final TreeMap<Integer, Integer>[] snapshots;
        private int snapId = 0;

        @SuppressWarnings("unchecked")
        public TreeMapSnapshotArray(int length) {
            this.snapshots = new TreeMap[length];
            for (int i = 0; i < length; i++) {
                snapshots[i] = new TreeMap<>();
                snapshots[i].put(0, 0);
            }
        }

        public void set(int index, int val) {
            snapshots[index].put(snapId, val);
        }

        public int snap() {
            return snapId++;
        }

        public int get(int index, int snapId) {
            return snapshots[index].floorEntry(snapId).getValue();
        }
    }

    /**
     * Helper: Materialize a full integer array view at a given snapshot ID.
     */
    public int[] materializeSnapshot(int snapId) {
        int[] view = new int[history.length];
        for (int i = 0; i < history.length; i++) {
            view[i] = get(i, snapId);
        }
        return view;
    }

    /**
     * Helper: Count total distinct recorded version nodes across all indices.
     */
    public int totalVersionNodes() {
        int count = 0;
        for (List<int[]> list : history) count += list.size();
        return count;
    }

    public static void main(String[] args) {
        SystemDesign_P4_SnapshotArray snapArr = new SystemDesign_P4_SnapshotArray(3);
        TreeMapSnapshotArray treeSnap = new TreeMapSnapshotArray(3);
        snapArr.set(0, 5);
        treeSnap.set(0, 5);
        int s0 = snapArr.snap();
        treeSnap.snap();
        snapArr.set(0, 6);
        snapArr.set(2, 9);
        System.out.println("get(0, snap 0): " + snapArr.get(0, s0)
                + " / " + treeSnap.get(0, s0));
        int s1 = snapArr.snap();
        System.out.println("Snap 1 Full View: "
                + Arrays.toString(snapArr.materializeSnapshot(s1))
                + ", Nodes=" + snapArr.totalVersionNodes());
    }
}
