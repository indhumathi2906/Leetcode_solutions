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
                candies[i] = Math.max(candies[i], candies[i + 1] + 1);
            }
            total += candies[i];
        }
        return total;
    }
}
