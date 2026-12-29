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

        // When non-max tasks fill all gaps, tasks.length exceeds framedSlots cleanly
        int framedSlots = (maxFreq - 1) * (n + 1) + maxCount;
        return Math.max(tasks.length, framedSlots);
    }

    /**
     * Approach 2: Max-Heap + Cooldown Queue Simulation.
     * Directly schedules highest-frequency available tasks tick-by-tick.
     */
    public int leastIntervalHeap(char[] tasks, int n) {
        if (tasks == null || tasks.length == 0) return 0;
        int[] freq = new int[26];
        for (char t : tasks) freq[t - 'A']++;

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int f : freq) {
            if (f > 0) maxHeap.offer(f);
        }

        Deque<int[]> cooldown = new ArrayDeque<>(); // {remainingFreq, readyTick}
        int tick = 0;
        while (!maxHeap.isEmpty() || !cooldown.isEmpty()) {
            tick++;
            if (!maxHeap.isEmpty()) {
                int rem = maxHeap.poll() - 1;
                if (rem > 0) {
                    // Executed at `tick`, identical task becomes eligible again right after `tick + n`
                    cooldown.offer(new int[]{rem, tick + n});
                }
            }
            if (!cooldown.isEmpty() && cooldown.peek()[1] == tick) {
                maxHeap.offer(cooldown.poll()[0]);
            }
        }
        return tick;
    }

    /**
     * Approach 3: Build Concrete Execution Timeline String (Including '_' Idle Slots).
     */
    public String buildExecutionTimeline(char[] tasks, int n) {
        int[] freq = new int[26];
        for (char t : tasks) freq[t - 'A']++;

        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (a, b) -> b[1] != a[1] ? Integer.compare(b[1], a[1]) : Integer.compare(a[0], b[0]));
        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) pq.offer(new int[]{i, freq[i]});
        }

        StringBuilder timeline = new StringBuilder();
        Deque<int[]> waitQueue = new ArrayDeque<>(); // {charIdx, remFreq, readyTick}
        int tick = 0;

        while (!pq.isEmpty() || !waitQueue.isEmpty()) {
            tick++;
            if (!pq.isEmpty()) {
                int[] task = pq.poll();
                timeline.append((char) ('A' + task[0]));
                if (--task[1] > 0) {
                    waitQueue.offer(new int[]{task[0], task[1], tick + n});
                }
            } else {
                timeline.append('_');
            }
            if (!waitQueue.isEmpty() && waitQueue.peek()[2] == tick) {
                int[] ready = waitQueue.poll();
                pq.offer(new int[]{ready[0], ready[1]});
            }
        }
        return timeline.toString();
    }

    /**
     * Helper: Count total unavoidable CPU idle ticks inserted under optimal schedule.
     */
    public int minimumIdleTicks(char[] tasks, int n) {
        return leastInterval(tasks, n) - tasks.length;
    }

    public static void main(String[] args) {
        GreedyAlloc_P1_TaskScheduler solver = new GreedyAlloc_P1_TaskScheduler();
        char[] tasks = {'A', 'A', 'A', 'B', 'B', 'B'};
        System.out.println("Formula Intervals (n=2): " + solver.leastInterval(tasks, 2));
        System.out.println("Heap Sim Intervals (n=2): " + solver.leastIntervalHeap(tasks, 2));
        System.out.println("Timeline (n=2): " + solver.buildExecutionTimeline(tasks, 2));
        System.out.println("Idle ticks: " + solver.minimumIdleTicks(tasks, 2));
    }
}
