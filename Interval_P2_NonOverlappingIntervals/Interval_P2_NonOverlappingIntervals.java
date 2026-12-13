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
            // Boundary equality (start == prevEnd) is valid and non-overlapping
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
                // Keeping the smaller end time greedily maximizes capacity for later intervals
                prevEnd = Math.min(prevEnd, intervals[i][1]);
            } else {
                prevEnd = intervals[i][1];
            }
        }
        return removals;
    }

    /**
     * Approach 3: Maximum Disjoint Subset DP with Binary Search.
     * Verifies greedy optimality via weighted/unweighted interval DP.
     */
    public int eraseOverlapDP(int[][] intervals) {
        if (intervals == null || intervals.length <= 1) {
            return 0;
        }
        int n = intervals.length;
        int[][] sorted = Arrays.copyOf(intervals, n);
        Arrays.sort(sorted, Comparator.comparingInt(a -> a[1]));

        int[] ends = new int[n];
        for (int i = 0; i < n; i++) ends[i] = sorted[i][1];

        int[] dp = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int pred = upperBound(ends, sorted[i][0], i);
            dp[i + 1] = Math.max(dp[i], dp[pred] + 1);
        }
        return n - dp[n];
    }

    private int upperBound(int[] ends, int targetStart, int limit) {
        int lo = 0, hi = limit;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (ends[mid] <= targetStart) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }

    /**
     * Helper: Return the maximum number of non-overlapping intervals that can be kept.
     */
    public int maxDisjointCount(int[][] intervals) {
        if (intervals == null || intervals.length == 0) return 0;
        return intervals.length - eraseOverlapIntervals(intervals);
    }

    public static void main(String[] args) {
        Interval_P2_NonOverlappingIntervals solver = new Interval_P2_NonOverlappingIntervals();
        int[][] iv1 = {{1, 2}, {2, 3}, {3, 4}, {1, 3}};
        int[][] iv2 = {{1, 2}, {1, 2}, {1, 2}};
        System.out.println("End-Sort Removals: " + solver.eraseOverlapIntervals(iv1));
        System.out.println("Start-Sort Removals: " + solver.eraseOverlapSortByStart(iv2));
        System.out.println("DP Binary Search Removals: " + solver.eraseOverlapDP(iv1));
        System.out.println("Max Kept Count: " + solver.maxDisjointCount(iv1));
    }
}
