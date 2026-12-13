package Interval_P1_InsertInterval;

import java.util.*;

/**
 * LeetCode 57: Insert Interval
 * Insert a new interval into a sorted list of non-overlapping intervals
 * and merge any overlapping intervals if necessary.
 */
public class Interval_P1_InsertInterval {

    /**
     * Approach 1: Three-Phase Linear Scan.
     * Time Complexity: O(N), Space Complexity: O(N).
     */
    public int[][] insert(int[][] intervals, int[] newInterval) {
        if (intervals == null || intervals.length == 0) {
            return new int[][]{{newInterval[0], newInterval[1]}};
        }

        List<int[]> result = new ArrayList<>();
        int start = newInterval[0];
        int end = newInterval[1];
        int i = 0;
        int n = intervals.length;

        while (i < n && intervals[i][1] < start) {
            result.add(intervals[i]);
            i++;
        }

        while (i < n && intervals[i][0] <= end) {
            start = Math.min(start, intervals[i][0]);
            end = Math.max(end, intervals[i][1]);
            i++;
        }
        result.add(new int[]{start, end});

        while (i < n) {
            result.add(intervals[i]);
            i++;
        }
        return result.toArray(new int[result.size()][]);
    }
}
