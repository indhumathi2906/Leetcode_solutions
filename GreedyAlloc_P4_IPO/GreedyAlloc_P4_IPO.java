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
        // When every project is affordable upfront, select top-k profits with a size-k min-heap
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
            // Capital only increases monotonically, so `ptr` advances across `projects` strictly once
            while (ptr < n && projects[ptr][0] <= currentCap) {
                maxProfitHeap.offer(projects[ptr][1]);
                ptr++;
            }
            if (maxProfitHeap.isEmpty()) break;
            currentCap += maxProfitHeap.poll();
        }
        return currentCap;
    }

    /**
     * Approach 2: Classic Dual-Heap (Min-Capital Heap + Max-Profit Heap).
     * Avoids manual index pointers and cleanly models streaming project discovery.
     */
    public int findMaximizedCapitalDualHeap(int k, int w, int[] profits, int[] capital) {
        int n = profits.length;
        PriorityQueue<int[]> locked = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        for (int i = 0; i < n; i++) {
            locked.offer(new int[]{capital[i], profits[i]});
        }
        PriorityQueue<Integer> available = new PriorityQueue<>(Collections.reverseOrder());

        int cap = w;
        for (int i = 0; i < k; i++) {
            while (!locked.isEmpty() && locked.peek()[0] <= cap) {
                available.offer(locked.poll()[1]);
            }
            if (available.isEmpty()) break;
            cap += available.poll();
        }
        return cap;
    }

    /**
     * Helper: Reconstruct sequence of chosen project indices achieving maximum capital.
     */
    public List<Integer> selectOptimalProjects(int k, int w, int[] profits, int[] capital) {
        int n = profits.length;
        int[][] indexed = new int[n][3];
        for (int i = 0; i < n; i++) {
            indexed[i][0] = capital[i];
            indexed[i][1] = profits[i];
            indexed[i][2] = i;
        }
        Arrays.sort(indexed, Comparator.comparingInt(a -> a[0]));

        PriorityQueue<int[]> maxHeap = new PriorityQueue<>(
                (a, b) -> Integer.compare(b[1], a[1]));
        List<Integer> chosen = new ArrayList<>();
        int ptr = 0, cap = w;

        for (int step = 0; step < Math.min(k, n); step++) {
            while (ptr < n && indexed[ptr][0] <= cap) {
                maxHeap.offer(indexed[ptr++]);
            }
            if (maxHeap.isEmpty()) break;
            int[] best = maxHeap.poll();
            cap += best[1];
            chosen.add(best[2]);
        }
        return chosen;
    }

    /**
     * Helper: Count total projects initially unlocked by starting capital `w`.
     */
    public int countInitiallyUnlocked(int w, int[] capital) {
        int count = 0;
        for (int c : capital) {
            if (c <= w) count++;
        }
        return count;
    }

    public static void main(String[] args) {
        GreedyAlloc_P4_IPO solver = new GreedyAlloc_P4_IPO();
        int[] profits = {1, 2, 3};
        int[] capital = {0, 1, 1};
        System.out.println("Sorted+Heap Max Cap (k=2, w=0): "
                + solver.findMaximizedCapital(2, 0, profits, capital));
        System.out.println("Dual-Heap Max Cap (k=3, w=0): "
                + solver.findMaximizedCapitalDualHeap(3, 0, profits, new int[]{0, 1, 2}));
        System.out.println("Chosen Project Indices: "
                + solver.selectOptimalProjects(2, 0, profits, capital));
        System.out.println("Initially Unlocked (w=0): "
                + solver.countInitiallyUnlocked(0, capital));
    }
}
