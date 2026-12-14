package RangeQuery_P3_RangeModule;

import java.util.*;

/**
 * LeetCode 715: Range Module
 * Track half-open ranges [left, right) with addRange, queryRange, and removeRange.
 */
public class RangeQuery_P3_RangeModule {

    // Stores disjoint tracked intervals as start -> end for half-open [start, end)
    private final TreeMap<Integer, Integer> intervals = new TreeMap<>();

    public RangeQuery_P3_RangeModule() {
    }

    /**
     * Approach 1: Balanced TreeMap Maintaining Disjoint Merged Intervals.
     * Amortized Time: O(log N) per operation.
     */
    public void addRange(int left, int right) {
        if (left >= right) return;
        Integer start = intervals.floorKey(left);
        // Absorb adjacent or overlapping left interval because [a,b) and [b,c) merge
        if (start != null && intervals.get(start) >= left) {
            left = start;
        }
        Map.Entry<Integer, Integer> cur = intervals.ceilingEntry(left);
        while (cur != null && cur.getKey() <= right) {
            right = Math.max(right, cur.getValue());
            intervals.remove(cur.getKey());
            cur = intervals.ceilingEntry(left);
        }
        intervals.put(left, right);
    }

    public boolean queryRange(int left, int right) {
        if (left >= right) return true;
        Map.Entry<Integer, Integer> floor = intervals.floorEntry(left);
        return floor != null && floor.getValue() >= right;
    }

    public void removeRange(int left, int right) {
        if (left >= right) return;
        Map.Entry<Integer, Integer> floor = intervals.floorEntry(left);
        if (floor != null && floor.getValue() > left) {
            int oldStart = floor.getKey();
            int oldEnd = floor.getValue();
            intervals.put(oldStart, left);
            // Split interval into [oldStart, left) and [right, oldEnd) when hole stays inside
            if (oldEnd > right) {
                intervals.put(right, oldEnd);
                return;
            }
        }
        Map.Entry<Integer, Integer> cur = intervals.ceilingEntry(left);
        while (cur != null && cur.getKey() < right) {
            int curEnd = cur.getValue();
            intervals.remove(cur.getKey());
            if (curEnd > right) {
                intervals.put(right, curEnd);
                break;
            }
            cur = intervals.ceilingEntry(left);
        }
    }

    /**
     * Approach 2: Dynamic Implicit Segment Tree with Lazy Coverage Tagging.
     */
    public static class DynamicSegTreeRangeModule {
        private static final int MAX_COORD = 1_000_000_000;

        private static class Node {
            Node left, right;
            boolean covered;
            int lazy; // 0 = no pending, 1 = mark covered, -1 = mark uncovered
        }

        private final Node root = new Node();

        public void addRange(int left, int right) {
            update(root, 0, MAX_COORD, left, right - 1, 1);
        }

        public boolean queryRange(int left, int right) {
            return query(root, 0, MAX_COORD, left, right - 1);
        }

        public void removeRange(int left, int right) {
            update(root, 0, MAX_COORD, left, right - 1, -1);
        }

        private void pushDown(Node node) {
            if (node.left == null) node.left = new Node();
            if (node.right == null) node.right = new Node();
            if (node.lazy != 0) {
                boolean val = node.lazy == 1;
                node.left.covered = val;
                node.left.lazy = node.lazy;
                node.right.covered = val;
                node.right.lazy = node.lazy;
                node.lazy = 0;
            }
        }

        private void update(Node node, int l, int r, int ql, int qr, int op) {
            if (ql <= l && r <= qr) {
                node.covered = (op == 1);
                node.lazy = op;
                return;
            }
            pushDown(node);
            int mid = l + (r - l) / 2;
            if (ql <= mid) update(node.left, l, mid, ql, qr, op);
            if (qr > mid) update(node.right, mid + 1, r, ql, qr, op);
            node.covered = node.left.covered && node.right.covered;
        }

        private boolean query(Node node, int l, int r, int ql, int qr) {
            if (ql <= l && r <= qr) return node.covered;
            if (node.lazy == 1) return true;
            if (node.lazy == -1) return false;
            pushDown(node);
            int mid = l + (r - l) / 2;
            boolean ok = true;
            if (ql <= mid) ok = query(node.left, l, mid, ql, qr);
            if (ok && qr > mid) ok = query(node.right, mid + 1, r, ql, qr);
            return ok;
        }
    }

    /**
     * Helper: Count total covered integer span currently stored in the TreeMap.
     */
    public long totalTrackedLength() {
        long total = 0;
        for (Map.Entry<Integer, Integer> entry : intervals.entrySet()) {
            total += (long) entry.getValue() - entry.getKey();
        }
        return total;
    }

    /**
     * Helper: Return snapshot of currently active disjoint intervals.
     */
    public List<int[]> snapshotIntervals() {
        List<int[]> list = new ArrayList<>(intervals.size());
        for (Map.Entry<Integer, Integer> entry : intervals.entrySet()) {
            list.add(new int[]{entry.getKey(), entry.getValue()});
        }
        return list;
    }

    public static void main(String[] args) {
        RangeQuery_P3_RangeModule rm = new RangeQuery_P3_RangeModule();
        DynamicSegTreeRangeModule segRm = new DynamicSegTreeRangeModule();
        rm.addRange(10, 20);
        segRm.addRange(10, 20);
        rm.removeRange(14, 16);
        segRm.removeRange(14, 16);
        System.out.println("Query [10,14) TreeMap/Seg: "
                + rm.queryRange(10, 14) + " / " + segRm.queryRange(10, 14));
        System.out.println("Query [13,15) TreeMap/Seg: "
                + rm.queryRange(13, 15) + " / " + segRm.queryRange(13, 15));
        System.out.println("Query [16,17) TreeMap/Seg: "
                + rm.queryRange(16, 17) + " / " + segRm.queryRange(16, 17));
        System.out.println("Tracked Length: " + rm.totalTrackedLength());
    }
}
