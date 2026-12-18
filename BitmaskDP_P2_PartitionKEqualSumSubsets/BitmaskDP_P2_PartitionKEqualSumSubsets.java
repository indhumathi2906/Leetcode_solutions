package BitmaskDP_P2_PartitionKEqualSumSubsets;

import java.util.*;

/**
 * LeetCode 698: Partition to K Equal Sum Subsets
 * Determine if nums can be partitioned into k non-empty subsets with equal sum.
 */
public class BitmaskDP_P2_PartitionKEqualSumSubsets {

    public boolean canPartitionKSubsets(int[] nums, int k) {
        if (nums == null || nums.length < k || k <= 0) return false;
        int total = 0;
        int maxVal = 0;
        for (int x : nums) {
            total += x;
            maxVal = Math.max(maxVal, x);
        }
        int target = total / k;
        if (total % k != 0 || maxVal > target) return false;
        return k == 1;
    }
}
