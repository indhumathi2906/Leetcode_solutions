package Interval_P5_MaxProfitJobScheduling;

import java.util.*;

/**
 * LeetCode 1235: Maximum Profit in Job Scheduling (Weighted Interval Scheduling)
 * Schedule non-overlapping jobs [startTime[i], endTime[i]] with profit[i]
 * to maximize total profit.
 */
public class Interval_P5_MaxProfitJobScheduling {

    private static class Job {
        final int start;
        final int end;
        final int profit;

        Job(int start, int end, int profit) {
            this.start = start;
            this.end = end;
            this.profit = profit;
        }
    }

    /**
     * Approach 1: Sort by End Time + Bottom-Up DP + Binary Search.
     * Time Complexity: O(N log N), Space Complexity: O(N).
     */
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        if (startTime == null || startTime.length == 0) return 0;
        int n = startTime.length;
        Job[] jobs = new Job[n];
        for (int i = 0; i < n; i++) {
            jobs[i] = new Job(startTime[i], endTime[i], profit[i]);
        }
        Arrays.sort(jobs, Comparator.comparingInt(j -> j.end));

        int[] ends = new int[n];
        for (int i = 0; i < n; i++) ends[i] = jobs[i].end;

        int[] dp = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int latestCompatible = findLatestCompatible(ends, jobs[i].start, i);
            int takeProfit = dp[latestCompatible] + jobs[i].profit;
            int skipProfit = dp[i];
            dp[i + 1] = Math.max(skipProfit, takeProfit);
        }
        return dp[n];
    }

    private int findLatestCompatible(int[] ends, int targetStart, int hiLimit) {
        int lo = 0, hi = hiLimit;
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
}
