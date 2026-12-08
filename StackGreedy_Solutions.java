import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Deque;
import java.util.List;

/**
 * Combined Master File: Monotonic Stack & Greedy Series (5 Classic Problems)
 * Covers LC 739, LC 84, LC 56, LC 45, and LC 134.
 */
public class StackGreedy_Solutions {

    // 1. LeetCode 739: Daily Temperatures
    public static int[] dailyTemperatures(int[] temps) {
        int[] ans = new int[temps.length];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < temps.length; i++) {
            while (!stack.isEmpty() && temps[i] > temps[stack.peek()]) {
                int idx = stack.pop();
                ans[idx] = i - idx;
            }
            stack.push(i);
        }
        return ans;
    }

    // 2. LeetCode 84: Largest Rectangle in Histogram
    public static int largestRectangleArea(int[] heights) {
        Deque<Integer> stack = new ArrayDeque<>();
        int maxArea = 0;
        for (int i = 0; i <= heights.length; i++) {
            int h = (i == heights.length) ? 0 : heights[i];
            while (!stack.isEmpty() && h < heights[stack.peek()]) {
                int bar = heights[stack.pop()];
                int width = stack.isEmpty() ? i : i - stack.peek() - 1;
                maxArea = Math.max(maxArea, bar * width);
            }
            stack.push(i);
        }
        return maxArea;
    }

    // 3. LeetCode 56: Merge Intervals
    public static int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        List<int[]> res = new ArrayList<>();
        int[] cur = intervals[0].clone();
        res.add(cur);
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] <= cur[1]) cur[1] = Math.max(cur[1], intervals[i][1]);
            else { cur = intervals[i].clone(); res.add(cur); }
        }
        return res.toArray(new int[res.size()][]);
    }

    // 4. LeetCode 45: Jump Game II
    public static int jump(int[] nums) {
        int jumps = 0, curEnd = 0, farthest = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);
            if (i == curEnd) {
                jumps++;
                curEnd = farthest;
            }
        }
        return jumps;
    }

    // 5. LeetCode 134: Gas Station
    public static int canCompleteCircuit(int[] gas, int[] cost) {
        int total = 0, tank = 0, start = 0;
        for (int i = 0; i < gas.length; i++) {
            int net = gas[i] - cost[i];
            total += net;
            tank += net;
            if (tank < 0) { start = i + 1; tank = 0; }
        }
        return total >= 0 ? start : -1;
    }

    public static void main(String[] args) {
        System.out.println("P1 Daily Temps:     " + Arrays.toString(dailyTemperatures(new int[]{73,74,75,71,69,72,76,73})));
        System.out.println("P2 Max Histogram:   " + largestRectangleArea(new int[]{2,1,5,6,2,3}));
        System.out.println("P3 Merge Intervals: " + Arrays.deepToString(merge(new int[][]{{1,3},{2,6},{8,10}})));
        System.out.println("P4 Jump Game II:    " + jump(new int[]{2,3,1,1,4}));
        System.out.println("P5 Gas Station:     " + canCompleteCircuit(new int[]{1,2,3,4,5}, new int[]{3,4,5,1,2}));
    }
}
