package GreedyAlloc_P1_TaskScheduler;

import java.util.*;

/**
 * LeetCode 621: Task Scheduler
 * Schedule CPU tasks with mandatory `n` idle intervals between identical tasks
 * using the minimum total intervals.
 */
public class GreedyAlloc_P1_TaskScheduler {

    public int leastInterval(char[] tasks, int n) {
        if (tasks == null || tasks.length == 0) return 0;
        if (n == 0) return tasks.length;
        return tasks.length;
    }
}
