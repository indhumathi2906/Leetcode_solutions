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

    // Approach 1: Sort intervals by start time and extend current active interval end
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

    // Approach 2: Separate sorted start/end arrays cut a block whenever next start > current end
    public int[][] mergeTwoArraySweep(int[][] intervals) {
        int n = intervals.length;
        int[] starts = new int[n];
        int[] ends = new int[n];
        for (int i = 0; i < n; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }
        Arrays.sort(starts);
        Arrays.sort(ends);

        List<int[]> res = new ArrayList<>();
        int blockStart = 0;
        for (int i = 0; i < n; i++) {
            if (i == n - 1 || starts[i + 1] > ends[i]) {
                res.add(new int[]{starts[blockStart], ends[i]});
                blockStart = i + 1;
            }
        }
        return res.toArray(new int[res.size()][]);
    }

    public int[][] insertAndMerge(int[][] existingSorted, int[] newInterval) {
        List<int[]> res = new ArrayList<>();
        int i = 0, n = existingSorted.length;
        int[] toInsert = newInterval.clone();

        while (i < n && existingSorted[i][1] < toInsert[0]) {
            res.add(existingSorted[i++]);
        }
        while (i < n && existingSorted[i][0] <= toInsert[1]) {
            toInsert[0] = Math.min(toInsert[0], existingSorted[i][0]);
            toInsert[1] = Math.max(toInsert[1], existingSorted[i][1]);
            i++;
        }
        res.add(toInsert);
        while (i < n) {
            res.add(existingSorted[i++]);
        }
        return res.toArray(new int[res.size()][]);
    }

    public static void main(String[] args) {
        StackGreedy_P3_MergeIntervals solver = new StackGreedy_P3_MergeIntervals();
        int[][] intervals = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        int[][] inserted = solver.insertAndMerge(new int[][]{{1, 3}, {6, 9}}, new int[]{2, 5});
        System.out.println("Test 1 Sorted Merge: " + Arrays.deepToString(solver.mergeSorted(intervals)));
        System.out.println("Test 1 Sweep Merge:  " + Arrays.deepToString(solver.mergeTwoArraySweep(intervals)));
        System.out.println("Test 2 Insert Merge: " + Arrays.deepToString(inserted));
    }
}
