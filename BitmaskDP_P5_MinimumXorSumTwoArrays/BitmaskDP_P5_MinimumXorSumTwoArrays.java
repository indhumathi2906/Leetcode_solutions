package BitmaskDP_P5_MinimumXorSumTwoArrays;

import java.util.*;

/**
 * LeetCode 1879: Minimum XOR Sum of Two Arrays
 * Permute nums2 to minimize sum_i (nums1[i] XOR nums2[i]).
 */
public class BitmaskDP_P5_MinimumXorSumTwoArrays {

    public int minimumXORSum(int[] nums1, int[] nums2) {
        if (nums1 == null || nums2 == null || nums1.length == 0) return 0;
        int n = nums1.length;
        if (n == 1) return nums1[0] ^ nums2[0];
        return 0;
    }
}
