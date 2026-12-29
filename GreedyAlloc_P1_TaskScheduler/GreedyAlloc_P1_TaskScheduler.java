package GreedyAlloc_P1_TaskScheduler;

import java.util.*;

/**
 * LeetCode 621: Task Scheduler
 * Schedule CPU tasks with mandatory `n` idle intervals between identical tasks
 * using the minimum total intervals.
 */
public class GreedyAlloc_P1_TaskScheduler {

    /**
     * Approach 1: Closed-Form Max-Frequency Frame Calculation.
     * Arranges `maxFreq - 1` blocks of width `n + 1`, plus trailing ties `maxCount`.
     * Time Complexity: O(T), Space Complexity: O(1) (fixed 26 letters).
     */
    public int leastInterval(char[] tasks, int n) {
        if (tasks == null || tasks.length == 0) return 0;
        if (n == 0) return tasks.length;

        int[] freq = new int[26];
        int maxFreq = 0;
        for (char t : tasks) {
            int count = ++freq[t - 'A'];
            if (count > maxFreq) {
                maxFreq = count;
            }
        }

        int maxCount = 0;
        for (int f : freq) {
            if (f == maxFreq) {
                maxCount++;
            }
        }

        int framedSlots = (maxFreq - 1) * (n + 1) + maxCount;
        return Math.max(tasks.length, framedSlots);
    }
}
