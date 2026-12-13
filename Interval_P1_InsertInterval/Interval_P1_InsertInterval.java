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

        // Merge every existing interval touching or overlapping [start, end]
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

    /**
     * Approach 2: Binary Search Insertion Index + Merge Pass.
     * Time Complexity: O(N), Space Complexity: O(N).
     */
    public int[][] insertBinarySearch(int[][] intervals, int[] newInterval) {
        int n = intervals.length;
        int lo = 0, hi = n;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (intervals[mid][0] < newInterval[0]) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }

        List<int[]> merged = new ArrayList<>(n + 1);
        for (int i = 0; i < lo; i++) {
            addOrMerge(merged, intervals[i]);
        }
        addOrMerge(merged, new int[]{newInterval[0], newInterval[1]});
        for (int i = lo; i < n; i++) {
            addOrMerge(merged, intervals[i]);
        }
        return merged.toArray(new int[merged.size()][]);
    }

    private void addOrMerge(List<int[]> merged, int[] cur) {
        // Append directly when strictly disjoint; otherwise expand previous end
        if (merged.isEmpty() || merged.get(merged.size() - 1)[1] < cur[0]) {
            merged.add(cur);
        } else {
            int[] last = merged.get(merged.size() - 1);
            last[1] = Math.max(last[1], cur[1]);
        }
    }

    /**
     * Approach 3: Single-Pass Immutable Copy Scan without Mutating Input Arrays.
     */
    public int[][] insertSinglePass(int[][] intervals, int[] newInterval) {
        List<int[]> out = new ArrayList<>();
        int[] pending = new int[]{newInterval[0], newInterval[1]};
        boolean placed = false;

        for (int[] iv : intervals) {
            if (iv[1] < pending[0]) {
                out.add(iv);
            } else if (iv[0] > pending[1]) {
                if (!placed) {
                    out.add(pending);
                    placed = true;
                }
                out.add(iv);
            } else {
                pending[0] = Math.min(pending[0], iv[0]);
                pending[1] = Math.max(pending[1], iv[1]);
            }
        }
        if (!placed) out.add(pending);
        return out.toArray(new int[out.size()][]);
    }

    /**
     * Helper: Compute total covered length of a disjoint sorted interval array.
     */
    public long totalCoveredLength(int[][] intervals) {
        long total = 0;
        for (int[] iv : intervals) {
            total += (long) iv[1] - iv[0];
        }
        return total;
    }

    public static void main(String[] args) {
        Interval_P1_InsertInterval solver = new Interval_P1_InsertInterval();
        int[][] base = {{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}};
        int[] add = {4, 8};
        int[][] res1 = solver.insert(base, add);
        int[][] res2 = solver.insertBinarySearch(base, add);
        int[][] res3 = solver.insertSinglePass(base, add);
        System.out.println("Linear Scan: " + Arrays.deepToString(res1));
        System.out.println("Binary Search: " + Arrays.deepToString(res2));
        System.out.println("Single Pass: " + Arrays.deepToString(res3));
        System.out.println("Total Covered Span: " + solver.totalCoveredLength(res1));
    }
}
