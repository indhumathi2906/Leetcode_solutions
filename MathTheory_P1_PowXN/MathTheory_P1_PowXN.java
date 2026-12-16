package MathTheory_P1_PowXN;

/**
 * LeetCode 50: Pow(x, n)
 * Implement pow(x, n), which computes x raised to the integer power n.
 */
public class MathTheory_P1_PowXN {

    /**
     * Approach 1: Iterative Binary Exponentiation (Exponentiation by Squaring).
     * Uses 64-bit `long exp` so n = Integer.MIN_VALUE negates safely without overflow.
     * Time Complexity: O(log |N|), Space Complexity: O(1).
     */
    public double myPow(double x, int n) {
        if (n == 0 || x == 1.0) return 1.0;
        long exp = n;
        if (exp < 0) {
            x = 1.0 / x;
            exp = -exp;
        }

        double result = 1.0;
        double currentProduct = x;
        while (exp > 0) {
            if ((exp & 1L) == 1L) {
                result *= currentProduct;
            }
            currentProduct *= currentProduct;
            exp >>= 1;
        }
        return result;
    }

    /**
     * Approach 2: Recursive Divide-and-Conquer Fast Exponentiation.
     * Time Complexity: O(log |N|), Space Complexity: O(log |N|).
     */
    public double myPowRecursive(double x, int n) {
        long exp = n;
        if (exp < 0) {
            return 1.0 / fastPow(x, -exp);
        }
        return fastPow(x, exp);
    }

    private double fastPow(double x, long exp) {
        if (exp == 0) return 1.0;
        double half = fastPow(x, exp >> 1);
        return (exp & 1L) == 0L ? half * half : half * half * x;
    }

    /**
     * Approach 3: Modular Fast Exponentiation Helper ((base^exp) % mod).
     * Common building block for cryptography and competitive modular arithmetic.
     */
    public long modPow(long base, long exp, long mod) {
        if (mod == 1L) return 0L;
        long res = 1L;
        base %= mod;
        if (base < 0) base += mod;
        while (exp > 0) {
            if ((exp & 1L) == 1L) {
                res = (res * base) % mod;
            }
            base = (base * base) % mod;
            exp >>= 1;
        }
        return res;
    }

    /**
     * Helper: Compute modular multiplicative inverse for prime modulus using Fermat's Little Theorem.
     */
    public long modInversePrime(long a, long primeMod) {
        return modPow(a, primeMod - 2L, primeMod);
    }
}
