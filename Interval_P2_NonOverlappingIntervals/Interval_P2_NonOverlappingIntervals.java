package Interval_P2_NonOverlappingIntervals;

import java.util.*;

/**
 * LeetCode 435: Non-overlapping Intervals
 * Return the minimum number of intervals to remove so the remaining intervals
 * are pairwise non-overlapping (touching endpoints do not overlap).
 */
public class Interval_P2_NonOverlappingIntervals {

    /**
     * Approach 1: Greedy Activity Selection (Sort by End Time Ascending).
     * Maximizing kept disjoint intervals minimizes removals.
     * Time Complexity: O(N log N), Space Complexity: O(log N).
     */
    public int eraseOverlapIntervals(int[][] intervals) {
        if (intervals == null || intervals.length <= 1) {
            return 0;
        }
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[1]));

        int kept = 1;
        int prevEnd = intervals[0][1];
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] >= prevEnd) {
                kept++;
                prevEnd = intervals[i][1];
            }
        }
        return intervals.length - kept;
    }

    /**
     * Approach 2: Greedy Sort by Start Time Ascending.
     * On overlap, drop whichever interval ends later to leave more room ahead.
     * Time Complexity: O(N log N), Space Complexity: O(log N).
     */
    public int eraseOverlapSortByStart(int[][] intervals) {
        if (intervals == null || intervals.length <= 1) {
            return 0;
        }
        Arrays.sort(intervals, Comparator.comparingInt((int[] a) -> a[0])
                .thenComparingInt(a -> a[1]));

        int removals = 0;
        int prevEnd = intervals[0][1];
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] < prevEnd) {
                removals++;
                prevEnd = Math.min(prevEnd, intervals[i][1]);
            } else {
                prevEnd = intervals[i][1];
            }
        }
        return removals;
    }
}
