import java.util.*;

/**
 * Combined Master Java File: Intervals & Sweep-Line Scheduling Series
 * Covers LC 57 (Insert Interval), LC 435 (Non-overlapping Intervals),
 * LC 452 (Minimum Arrows to Burst Balloons), LC 253 (Meeting Rooms II),
 * and LC 1235 (Maximum Profit in Job Scheduling).
 */
public class Interval_Solutions {

    // 1. LC 57: Insert Interval
    public static int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> res = new ArrayList<>();
        int s = newInterval[0], e = newInterval[1], i = 0, n = intervals.length;
        while (i < n && intervals[i][1] < s) res.add(intervals[i++]);
        while (i < n && intervals[i][0] <= e) {
            s = Math.min(s, intervals[i][0]);
            e = Math.max(e, intervals[i][1]);
            i++;
        }
        res.add(new int[]{s, e});
        while (i < n) res.add(intervals[i++]);
        return res.toArray(new int[res.size()][]);
    }

    // 2. LC 435: Non-overlapping Intervals
    public static int eraseOverlapIntervals(int[][] intervals) {
        if (intervals.length <= 1) return 0;
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[1]));
        int kept = 1, end = intervals[0][1];
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] >= end) {
                kept++;
                end = intervals[i][1];
            }
        }
        return intervals.length - kept;
    }

    // 3. LC 452: Minimum Number of Arrows to Burst Balloons
    public static int findMinArrowShots(int[][] points) {
        if (points.length == 0) return 0;
        Arrays.sort(points, (a, b) -> Integer.compare(a[1], b[1]));
        int arrows = 1, x = points[0][1];
        for (int i = 1; i < points.length; i++) {
            if (points[i][0] > x) {
                arrows++;
                x = points[i][1];
            }
        }
        return arrows;
    }

    // 4. LC 253: Meeting Rooms II
    public static int minMeetingRooms(int[][] intervals) {
        int n = intervals.length;
        int[] starts = new int[n];
        int[] ends = new int[n];
        for (int i = 0; i < n; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }
        Arrays.sort(starts);
        Arrays.sort(ends);
        int rooms = 0, best = 0, s = 0, e = 0;
        while (s < n) {
            if (starts[s] < ends[e]) {
                best = Math.max(best, ++rooms);
                s++;
            } else {
                rooms--;
                e++;
            }
        }
        return best;
    }

    // 5. LC 1235: Maximum Profit in Job Scheduling
    public static int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int n = startTime.length;
        int[][] jobs = new int[n][3];
        for (int i = 0; i < n; i++) {
            jobs[i][0] = startTime[i];
            jobs[i][1] = endTime[i];
            jobs[i][2] = profit[i];
        }
        Arrays.sort(jobs, Comparator.comparingInt(a -> a[1]));
        int[] dp = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int lo = 0, hi = i;
            while (lo < hi) {
                int mid = lo + (hi - lo) / 2;
                if (jobs[mid][1] <= jobs[i][0]) lo = mid + 1;
                else hi = mid;
            }
            dp[i + 1] = Math.max(dp[i], dp[lo] + jobs[i][2]);
        }
        return dp[n];
    }

    public static void main(String[] args) {
        System.out.println("Insert Interval count: "
                + insert(new int[][]{{1, 3}, {6, 9}}, new int[]{2, 5}).length);
        System.out.println("Erase Overlaps: "
                + eraseOverlapIntervals(new int[][]{{1, 2}, {2, 3}, {3, 4}, {1, 3}}));
        System.out.println("Min Arrows: "
                + findMinArrowShots(new int[][]{{10, 16}, {2, 8}, {1, 6}, {7, 12}}));
        System.out.println("Meeting Rooms: "
                + minMeetingRooms(new int[][]{{0, 30}, {5, 10}, {15, 20}}));
        System.out.println("Job Profit: " + jobScheduling(
                new int[]{1, 2, 3, 3}, new int[]{3, 4, 5, 6}, new int[]{50, 10, 40, 70}));
    }
}
