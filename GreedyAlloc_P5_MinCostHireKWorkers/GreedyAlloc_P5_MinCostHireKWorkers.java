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
            // Dropping highest quality shrinks qualitySum while `w.ratio` remains feasible for all kept workers
            if (maxQualityHeap.size() > k) {
                qualitySum -= maxQualityHeap.poll();
            }
            if (maxQualityHeap.size() == k) {
                minCost = Math.min(minCost, w.ratio * qualitySum);
            }
        }
        return minCost;
    }

    /**
     * Approach 2: Exact Cross-Multiplication Sorting Variant (Avoids Floating-Point Sort Error).
     * Sorts indices by exact integer ratio comparison `wage[a] * quality[b] < wage[b] * quality[a]`.
     */
    public double mincostExactSort(int[] quality, int[] wage, int k) {
        int n = quality.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) order[i] = i;
        // Cross-multiplying avoids floating-point rounding drift when sorting exact fractions
        Arrays.sort(order, (a, b) -> Long.compare(
                (long) wage[a] * quality[b], (long) wage[b] * quality[a]));

        PriorityQueue<Integer> maxQ = new PriorityQueue<>(Collections.reverseOrder());
        long sumQ = 0;
        double best = Double.MAX_VALUE;
        for (int idx : order) {
            maxQ.offer(quality[idx]);
            sumQ += quality[idx];
            if (maxQ.size() > k) sumQ -= maxQ.poll();
            if (maxQ.size() == k) {
                best = Math.min(best, sumQ * ((double) wage[idx] / quality[idx]));
            }
        }
        return best;
    }

    /**
     * Helper: Reconstruct exact chosen worker indices achieving minimum hire cost.
     */
    public int[] selectOptimalTeamIndices(int[] quality, int[] wage, int k) {
        int n = quality.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) order[i] = i;
        Arrays.sort(order, (a, b) -> Long.compare(
                (long) wage[a] * quality[b], (long) wage[b] * quality[a]));

        PriorityQueue<int[]> maxQ = new PriorityQueue<>(
                (a, b) -> Integer.compare(b[0], a[0])); // {quality, origIdx}
        long sumQ = 0;
        double bestCost = Double.MAX_VALUE;
        int[] bestTeam = new int[k];

        for (int idx : order) {
            maxQ.offer(new int[]{quality[idx], idx});
            sumQ += quality[idx];
            if (maxQ.size() > k) {
                sumQ -= maxQ.poll()[0];
            }
            if (maxQ.size() == k) {
                double cost = sumQ * ((double) wage[idx] / quality[idx]);
                if (cost < bestCost) {
                    bestCost = cost;
                    int pos = 0;
                    for (int[] w : maxQ) bestTeam[pos++] = w[1];
                }
            }
        }
        Arrays.sort(bestTeam);
        return bestTeam;
    }

    /**
     * Helper: Compute effective pay rate (wage / quality) for the bottleneck worker of the team.
     */
    public double bottleneckPayRate(int[] quality, int[] wage, int k) {
        int[] team = selectOptimalTeamIndices(quality, wage, k);
        double maxRatio = 0.0;
        for (int idx : team) {
            maxRatio = Math.max(maxRatio, (double) wage[idx] / quality[idx]);
        }
        return maxRatio;
    }

    public static void main(String[] args) {
        GreedyAlloc_P5_MinCostHireKWorkers solver =
                new GreedyAlloc_P5_MinCostHireKWorkers();
        int[] q = {10, 20, 5};
        int[] w = {70, 50, 30};
        System.out.printf("Ratio+Heap Min Cost (k=2): %.5f%n",
                solver.mincostToHireWorkers(q, w, 2));
        System.out.printf("Exact Sort Min Cost (k=2): %.5f%n",
                solver.mincostExactSort(q, w, 2));
        System.out.println("Optimal Team Indices: "
                + Arrays.toString(solver.selectOptimalTeamIndices(q, w, 2)));
        System.out.printf("Bottleneck Pay Rate: %.2f%n",
                solver.bottleneckPayRate(q, w, 2));
    }
}
