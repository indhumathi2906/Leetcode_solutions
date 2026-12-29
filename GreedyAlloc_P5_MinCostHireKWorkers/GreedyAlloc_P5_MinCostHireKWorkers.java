package GreedyAlloc_P5_MinCostHireKWorkers;

import java.util.*;

/**
 * LeetCode 857: Minimum Cost to Hire K Workers
 * Hire k workers where each receives >= wage[i] and pay is strictly proportional to quality[i].
 * Return the minimum total cost.
 */
public class GreedyAlloc_P5_MinCostHireKWorkers {

    private static class Worker implements Comparable<Worker> {
        final int quality;
        final int wage;
        final double ratio;

        Worker(int quality, int wage) {
            this.quality = quality;
            this.wage = wage;
            this.ratio = (double) wage / quality;
        }

        @Override
        public int compareTo(Worker other) {
            return Double.compare(this.ratio, other.ratio);
        }
    }

    /**
     * Approach 1: Sort by Wage/Quality Ratio Ascending + K-Size Max-Heap of Qualities.
     * Any k-group paid at group's max ratio `R` costs `R * sum(qualities)`.
     * Time Complexity: O(N log N), Space Complexity: O(N).
     */
    public double mincostToHireWorkers(int[] quality, int[] wage, int k) {
        if (quality == null || wage == null || k <= 0 || quality.length < k) return 0.0;
        int n = quality.length;
        Worker[] workers = new Worker[n];
        for (int i = 0; i < n; i++) {
            workers[i] = new Worker(quality[i], wage[i]);
        }
        Arrays.sort(workers);

        PriorityQueue<Integer> maxQualityHeap = new PriorityQueue<>(Collections.reverseOrder());
        int qualitySum = 0;
        double minCost = Double.MAX_VALUE;

        for (Worker w : workers) {
            maxQualityHeap.offer(w.quality);
            qualitySum += w.quality;
            if (maxQualityHeap.size() > k) {
                qualitySum -= maxQualityHeap.poll();
            }
            if (maxQualityHeap.size() == k) {
                minCost = Math.min(minCost, w.ratio * qualitySum);
            }
        }
        return minCost;
    }
}
