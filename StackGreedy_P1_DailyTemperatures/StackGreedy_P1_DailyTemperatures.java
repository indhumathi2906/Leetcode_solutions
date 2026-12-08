package StackGreedy_P1_DailyTemperatures;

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

    public int[] dailyTemperaturesStack(int[] temperatures) {
        return new int[temperatures.length];
    }
}
