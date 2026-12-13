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
            // Recurrence compares taking job i (with best non-overlapping prefix) vs skipping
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

    /**
     * Approach 2: Sort by Start Time + Bottom-Up Backward DP + Binary Search.
     * Time Complexity: O(N log N), Space Complexity: O(N).
     */
    public int jobSchedulingByStart(int[] startTime, int[] endTime, int[] profit) {
        int n = startTime.length;
        Job[] jobs = new Job[n];
        for (int i = 0; i < n; i++) {
            jobs[i] = new Job(startTime[i], endTime[i], profit[i]);
        }
        Arrays.sort(jobs, Comparator.comparingInt(j -> j.start));

        int[] dp = new int[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            int nextIdx = findFirstAtOrAfter(jobs, jobs[i].end, i + 1, n);
            dp[i] = Math.max(dp[i + 1], jobs[i].profit + dp[nextIdx]);
        }
        return dp[0];
    }

    private int findFirstAtOrAfter(Job[] jobs, int targetEnd, int lo, int hi) {
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (jobs[mid].start < targetEnd) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }

    /**
     * Approach 3: Min-Heap Chain Sweep DP (Sorted by Start Time).
     * Maintains active jobs ordered by end time and tracks best finished chain profit.
     */
    public int jobSchedulingMinHeap(int[] startTime, int[] endTime, int[] profit) {
        int n = startTime.length;
        Job[] jobs = new Job[n];
        for (int i = 0; i < n; i++) {
            jobs[i] = new Job(startTime[i], endTime[i], profit[i]);
        }
        Arrays.sort(jobs, Comparator.comparingInt(j -> j.start));

        // Heap stores {endTime, cumulativeProfit}
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        int maxFinishedProfit = 0;
        for (Job job : jobs) {
            // Pop all chains finishing at or before job.start to update best predecessor
            while (!pq.isEmpty() && pq.peek()[0] <= job.start) {
                maxFinishedProfit = Math.max(maxFinishedProfit, pq.poll()[1]);
            }
            pq.offer(new int[]{job.end, maxFinishedProfit + job.profit});
        }
        while (!pq.isEmpty()) {
            maxFinishedProfit = Math.max(maxFinishedProfit, pq.poll()[1]);
        }
        return maxFinishedProfit;
    }

    /**
     * Helper: Reconstruct chosen job indices achieving the optimal total profit.
     */
    public List<Integer> reconstructSelectedJobs(int[] startTime, int[] endTime, int[] profit) {
        int n = startTime.length;
        int[][] indexed = new int[n][4];
        for (int i = 0; i < n; i++) {
            indexed[i][0] = startTime[i];
            indexed[i][1] = endTime[i];
            indexed[i][2] = profit[i];
            indexed[i][3] = i;
        }
        Arrays.sort(indexed, Comparator.comparingInt(a -> a[1]));

        int[] ends = new int[n];
        for (int i = 0; i < n; i++) ends[i] = indexed[i][1];

        int[] dp = new int[n + 1];
        boolean[] picked = new boolean[n];
        for (int i = 0; i < n; i++) {
            int pred = findLatestCompatible(ends, indexed[i][0], i);
            int take = dp[pred] + indexed[i][2];
            if (take > dp[i]) {
                dp[i + 1] = take;
                picked[i] = true;
            } else {
                dp[i + 1] = dp[i];
            }
        }

        List<Integer> chosen = new ArrayList<>();
        int idx = n - 1;
        while (idx >= 0) {
            if (picked[idx]) {
                chosen.add(indexed[idx][3]);
                idx = findLatestCompatible(ends, indexed[idx][0], idx) - 1;
            } else {
                idx--;
            }
        }
        Collections.reverse(chosen);
        return chosen;
    }

    public static void main(String[] args) {
        Interval_P5_MaxProfitJobScheduling solver = new Interval_P5_MaxProfitJobScheduling();
        int[] start = {1, 2, 3, 4, 6};
        int[] end = {3, 5, 10, 6, 9};
        int[] profit = {20, 20, 100, 70, 60};
        System.out.println("End-Sort DP Profit: " + solver.jobScheduling(start, end, profit));
        System.out.println("Start-Sort DP Profit: "
                + solver.jobSchedulingByStart(start, end, profit));
        System.out.println("Min-Heap Chain Profit: "
                + solver.jobSchedulingMinHeap(start, end, profit));
        System.out.println("Chosen Job Indices: "
                + solver.reconstructSelectedJobs(start, end, profit));
    }
}
