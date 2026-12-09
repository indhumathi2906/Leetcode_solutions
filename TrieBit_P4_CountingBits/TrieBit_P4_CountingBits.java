package TrieBit_P4_CountingBits;

import java.util.Arrays;

/**
 * LeetCode 338: Counting Bits
 *
 * Given an integer n, return an array ans of length n + 1 such that for each i (0 <= i <= n),
 * ans[i] is the number of 1's in the binary representation of i.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N) output array
 */
public class TrieBit_P4_CountingBits {

    public int[] countBits(int n) {
        if (n < 0) {
            return new int[0];
        }
        return countBitsShiftDP(n);
    }

    // Approach 1: Removing the least-significant bit gives i >> 1, already computed earlier
    public int[] countBitsShiftDP(int n) {
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            dp[i] = dp[i >> 1] + (i & 1);
        }
        return dp;
    }

    // Approach 2: Clearing the rightmost set bit via i & (i - 1) reduces popcount by exactly 1
    public int[] countBitsKernighanDP(int n) {
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            dp[i] = dp[i & (i - 1)] + 1;
        }
        return dp;
    }

    // Approach 3: Stripping the leading power-of-two MSB reduces i to i - offset
    public int[] countBitsMsbOffset(int n) {
        int[] dp = new int[n + 1];
        int offset = 1;
        for (int i = 1; i <= n; i++) {
            if (offset * 2 == i) {
                offset = i;
            }
            dp[i] = 1 + dp[i - offset];
        }
        return dp;
    }

    public static void main(String[] args) {
        TrieBit_P4_CountingBits solver = new TrieBit_P4_CountingBits();
        System.out.println("Test 1 Shift DP (5):     " + Arrays.toString(solver.countBitsShiftDP(5)));
        System.out.println("Test 1 Kernighan DP (5): " + Arrays.toString(solver.countBitsKernighanDP(5)));
        System.out.println("Test 1 MSB Offset (5):   " + Arrays.toString(solver.countBitsMsbOffset(5)));
        System.out.println("Test 2 Zero:             " + Arrays.toString(solver.countBits(0)));
    }
}
