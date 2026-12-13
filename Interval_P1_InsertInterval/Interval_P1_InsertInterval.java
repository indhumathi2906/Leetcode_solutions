package Interval_P1_InsertInterval;

import java.util.*;

/**
 * LeetCode 57: Insert Interval
 * Insert a new interval into a sorted list of non-overlapping intervals
 * and merge any overlapping intervals if necessary.
 */
public class Interval_P1_InsertInterval {

    public int[][] insert(int[][] intervals, int[] newInterval) {
        if (intervals == null || intervals.length == 0) {
            return new int[][]{{newInterval[0], newInterval[1]}};
        }
        return new int[0][];
    }
}
