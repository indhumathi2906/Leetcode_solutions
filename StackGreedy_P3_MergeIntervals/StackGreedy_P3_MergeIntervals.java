package StackGreedy_P3_MergeIntervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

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
        int[][] sorted = new int[intervals.length][];
        for (int i = 0; i < intervals.length; i++) sorted[i] = intervals[i].clone();
        Arrays.sort(sorted, Comparator.comparingInt(a -> a[0]));

        List<int[]> merged = new ArrayList<>();
        int[] current = sorted[0];
        merged.add(current);

        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i][0] <= current[1]) {
                current[1] = Math.max(current[1], sorted[i][1]);
            } else {
                current = sorted[i];
                merged.add(current);
            }
        }
        return merged.toArray(new int[merged.size()][]);
    }
}
