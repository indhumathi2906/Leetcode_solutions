package GreedyAlloc_P4_IPO;

import java.util.*;

/**
 * LeetCode 502: IPO (Capital-Constrained Maximum Profit)
 * Select at most k distinct projects sequentially where starting project i
 * requires current capital >= capital[i] and adds profits[i] upon completion.
 */
public class GreedyAlloc_P4_IPO {

    private int quickAllUnlockedMax(int k, int w, int[] profits) {
        PriorityQueue<Integer> topK = new PriorityQueue<>();
        for (int p : profits) {
            topK.offer(p);
            if (topK.size() > k) topK.poll();
        }
        int total = w;
        for (int p : topK) total += p;
        return total;
    }

    /**
     * Approach 1: Sorted Capital Array + Single Max-Heap of Affordable Profits.
     * Includes fast-path when initial capital already unlocks every project.
     * Time Complexity: O(N log N + K log N), Space Complexity: O(N).
     */
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        if (k <= 0 || profits == null || profits.length == 0) return w;
        int n = profits.length;
        boolean allAffordable = true;
        for (int cap : capital) {
            if (cap > w) {
                allAffordable = false;
                break;
            }
        }
        if (allAffordable) {
            return quickAllUnlockedMax(Math.min(k, n), w, profits);
        }

        int[][] projects = new int[n][2];
        for (int i = 0; i < n; i++) {
            projects[i][0] = capital[i];
            projects[i][1] = profits[i];
        }
        Arrays.sort(projects, Comparator.comparingInt(a -> a[0]));

        PriorityQueue<Integer> maxProfitHeap = new PriorityQueue<>(Collections.reverseOrder());
        int ptr = 0;
        int currentCap = w;

        for (int step = 0; step < Math.min(k, n); step++) {
            while (ptr < n && projects[ptr][0] <= currentCap) {
                maxProfitHeap.offer(projects[ptr][1]);
                ptr++;
            }
            if (maxProfitHeap.isEmpty()) break;
            currentCap += maxProfitHeap.poll();
        }
        return currentCap;
    }
}
