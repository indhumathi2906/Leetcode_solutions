package GreedyAlloc_P2_Candy;

import java.util.*;

/**
 * LeetCode 135: Candy
 * Distribute minimum candies so each child gets >= 1 candy and any child
 * with a strictly higher rating than an adjacent neighbor gets strictly more candies.
 */
public class GreedyAlloc_P2_Candy {

    /**
     * Approach 1: Two-Pass Bidirectional Greedy Constraints.
     * Left pass enforces left-neighbor slope; right pass merges right-neighbor slope via max.
     * Time Complexity: O(N), Space Complexity: O(N).
     */
    public int candy(int[] ratings) {
        if (ratings == null || ratings.length == 0) return 0;
        int n = ratings.length;
        int[] candies = new int[n];
        Arrays.fill(candies, 1);

        for (int i = 1; i < n; i++) {
            if (ratings[i] > ratings[i - 1]) {
                candies[i] = candies[i - 1] + 1;
            }
        }

        int total = candies[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1]) {
                // Taking Math.max keeps earlier left-slope constraint satisfied alongside right-slope
                candies[i] = Math.max(candies[i], candies[i + 1] + 1);
            }
            total += candies[i];
        }
        return total;
    }

    /**
     * Approach 2: Single-Pass Constant-Space Up/Down/Peak Counter (`O(1)` Space).
     * Counts consecutive rising (`up`), falling (`down`), and peak heights analytically.
     * Time Complexity: O(N), Space Complexity: O(1).
     */
    public int candyConstantSpace(int[] ratings) {
        if (ratings == null || ratings.length == 0) return 0;
        int n = ratings.length;
        int total = 1;
        int up = 0;
        int down = 0;
        int peak = 0;

        for (int i = 1; i < n; i++) {
            if (ratings[i] > ratings[i - 1]) {
                up++;
                peak = up;
                down = 0;
                total += 1 + up;
            } else if (ratings[i] == ratings[i - 1]) {
                up = 0;
                down = 0;
                peak = 0;
                total += 1;
            } else {
                up = 0;
                down++;
                // Peak already owns `1 + peak` candies; only raise peak once `down > peak`
                total += 1 + down + (peak >= down ? -1 : 0);
            }
        }
        return total;
    }

    /**
     * Helper: Return the full minimal per-child candy distribution array.
     */
    public int[] candyDistribution(int[] ratings) {
        int n = ratings.length;
        int[] candies = new int[n];
        Arrays.fill(candies, 1);
        for (int i = 1; i < n; i++) {
            if (ratings[i] > ratings[i - 1]) candies[i] = candies[i - 1] + 1;
        }
        for (int i = n - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1]) {
                // Taking Math.max keeps earlier left-slope constraint satisfied alongside right-slope
                candies[i] = Math.max(candies[i], candies[i + 1] + 1);
            }
        }
        return candies;
    }

    /**
     * Helper: Verify every adjacent higher-rating invariant holds for a candidate assignment.
     */
    public boolean verifyCandies(int[] ratings, int[] candies) {
        for (int i = 0; i < ratings.length; i++) {
            if (candies[i] < 1) return false;
            if (i > 0 && ratings[i] > ratings[i - 1] && candies[i] <= candies[i - 1]) return false;
            if (i + 1 < ratings.length && ratings[i] > ratings[i + 1]
                    && candies[i] <= candies[i + 1]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        GreedyAlloc_P2_Candy solver = new GreedyAlloc_P2_Candy();
        int[] r1 = {1, 0, 2};
        int[] r2 = {1, 2, 87, 87, 87, 2, 1};
        int[] dist = solver.candyDistribution(r2);
        System.out.println("Two-Pass [1,0,2]: " + solver.candy(r1));
        System.out.println("O(1) Constant Space r2: " + solver.candyConstantSpace(r2));
        System.out.println("Distribution r2: " + Arrays.toString(dist)
                + ", valid=" + solver.verifyCandies(r2, dist));
    }
}
