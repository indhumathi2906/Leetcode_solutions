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

    public double mincostToHireWorkers(int[] quality, int[] wage, int k) {
        if (quality == null || wage == null || k <= 0 || quality.length < k) return 0.0;
        return 0.0;
    }
}
