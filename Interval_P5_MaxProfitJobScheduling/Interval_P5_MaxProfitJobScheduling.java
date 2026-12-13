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

    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        if (startTime == null || startTime.length == 0) return 0;
        return 0;
    }
}
