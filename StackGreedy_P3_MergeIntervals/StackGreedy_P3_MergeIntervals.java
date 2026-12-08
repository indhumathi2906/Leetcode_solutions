package StackGreedy_P3_MergeIntervals;

/**
 * LeetCode 56: Merge Intervals
 *
 * Given an array of intervals where intervals[i] = [start_i, end_i],
 * merge all overlapping intervals and return an array of non-overlapping intervals.
 *
 * Time Complexity: O(N log N)
 * Space Complexity: O(N) output
 */
public class StackGreedy_P3_MergeIntervals {

    public int[][] merge(int[][] intervals) {
        if (intervals == null || intervals.length <= 1) {
            return intervals == null ? new int[0][0] : intervals;
        }
        return mergeSorted(intervals);
    }

    public int[][] mergeSorted(int[][] intervals) {
        return intervals;
    }
}
