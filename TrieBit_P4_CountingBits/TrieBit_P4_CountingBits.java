package TrieBit_P4_CountingBits;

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

    public int[] countBitsShiftDP(int n) {
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            dp[i] = dp[i >> 1] + (i & 1);
        }
        return dp;
    }

    public int[] countBitsKernighanDP(int n) {
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            dp[i] = dp[i & (i - 1)] + 1;
        }
        return dp;
    }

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
}
