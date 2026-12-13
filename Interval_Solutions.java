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
}
