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

    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        if (k <= 0 || profits == null || profits.length == 0) return w;
        return w;
    }
}
