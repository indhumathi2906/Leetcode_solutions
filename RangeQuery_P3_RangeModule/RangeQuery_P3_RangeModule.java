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
}
