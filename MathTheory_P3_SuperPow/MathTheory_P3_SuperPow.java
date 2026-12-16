package MathTheory_P3_SuperPow;

/**
 * LeetCode 372: Super Pow
 * Compute (a ^ b) mod 1337 where b is a huge positive integer given as a digit array.
 */
public class MathTheory_P3_SuperPow {

    private static final int MOD = 1337;

    private int modPow(int base, int exp) {
        int res = 1;
        base %= MOD;
        while (exp > 0) {
            if ((exp & 1) == 1) {
                res = (res * base) % MOD;
            }
            base = (base * base) % MOD;
            exp >>= 1;
        }
        return res;
    }

    public int superPow(int a, int[] b) {
        if (b == null || b.length == 0) return 1;
        return 0;
    }
}
