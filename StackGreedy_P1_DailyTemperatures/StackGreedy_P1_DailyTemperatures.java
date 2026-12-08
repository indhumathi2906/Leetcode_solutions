package StackGreedy_P1_DailyTemperatures;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * LeetCode 739: Daily Temperatures
 *
 * Given an array of integers temperatures representing daily temperatures,
 * return an array answer such that answer[i] is the number of days to wait for a warmer temperature.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N) stack / O(1) backward jump
 */
public class StackGreedy_P1_DailyTemperatures {

    public int[] dailyTemperatures(int[] temperatures) {
        if (temperatures == null || temperatures.length == 0) {
            return new int[0];
        }
        return dailyTemperaturesStack(temperatures);
    }

    // Approach 1: Maintain unresolved day indices in strictly non-increasing temperature order
    public int[] dailyTemperaturesStack(int[] temperatures) {
        int n = temperatures.length;
        int[] answer = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int prevDay = stack.pop();
                answer[prevDay] = i - prevDay;
            }
            stack.push(i);
        }
        return answer;
    }

    // Approach 2: Follow precomputed warmer-day offsets backward in O(1) auxiliary space
    public int[] dailyTemperaturesOptimized(int[] temperatures) {
        int n = temperatures.length;
        int[] answer = new int[n];
        int hottest = 0;

        for (int currDay = n - 1; currDay >= 0; currDay--) {
            int currTemp = temperatures[currDay];
            if (currTemp >= hottest) {
                hottest = currTemp; // No future day is strictly warmer
                continue;
            }
            int days = 1;
            while (temperatures[currDay + days] <= currTemp) {
                days += answer[currDay + days]; // Skip directly to next warmer candidate
            }
            answer[currDay] = days;
        }
        return answer;
    }

    // Approach 3: Primitive int[] stack eliminates Integer autoboxing allocations
    public int[] dailyTemperaturesArrayStack(int[] temperatures) {
        int n = temperatures.length;
        int[] answer = new int[n];
        int[] stack = new int[n];
        int top = -1;

        for (int i = 0; i < n; i++) {
            while (top >= 0 && temperatures[i] > temperatures[stack[top]]) {
                int idx = stack[top--];
                answer[idx] = i - idx;
            }
            stack[++top] = i;
        }
        return answer;
    }

    public static void main(String[] args) {
        StackGreedy_P1_DailyTemperatures solver = new StackGreedy_P1_DailyTemperatures();
        int[] temps1 = {73, 74, 75, 71, 69, 72, 76, 73};
        int[] temps2 = {30, 40, 50, 60};
        System.out.println("Test 1 Stack:      " + Arrays.toString(solver.dailyTemperaturesStack(temps1)));
        System.out.println("Test 1 JumpTable:  " + Arrays.toString(solver.dailyTemperaturesOptimized(temps1)));
        System.out.println("Test 1 ArrayStack: " + Arrays.toString(solver.dailyTemperaturesArrayStack(temps1)));
        System.out.println("Test 2 Increasing: " + Arrays.toString(solver.dailyTemperatures(temps2)));
    }
}
