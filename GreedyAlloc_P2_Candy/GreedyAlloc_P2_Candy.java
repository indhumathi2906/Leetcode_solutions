package GreedyAlloc_P2_Candy;

import java.util.*;

/**
 * LeetCode 135: Candy
 * Distribute minimum candies so each child gets >= 1 candy and any child
 * with a strictly higher rating than an adjacent neighbor gets strictly more candies.
 */
public class GreedyAlloc_P2_Candy {

    public int candy(int[] ratings) {
        if (ratings == null || ratings.length == 0) return 0;
        if (ratings.length == 1) return 1;
        return ratings.length;
    }
}
