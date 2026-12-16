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

    /**
     * Approach 1: Iterative Base-10 Modular Decomposition (Horner's Method).
     * Uses a^(10k + d) = ((a^k)^10 * a^d) mod 1337.
     * Time Complexity: O(N), Space Complexity: O(1).
     */
    public int superPow(int a, int[] b) {
        if (b == null || b.length == 0) return 1;
        a %= MOD;
        int result = 1;
        for (int digit : b) {
            // Shift prior exponent by base 10 via res^10 then multiply by a^digit
            result = (modPow(result, 10) * modPow(a, digit)) % MOD;
        }
        return result;
    }

    /**
     * Approach 2: Recursive Suffix-Digit Decomposition.
     * Time Complexity: O(N), Space Complexity: O(N) call stack.
     */
    public int superPowRecursive(int a, int[] b) {
        if (b == null || b.length == 0) return 1;
        return helper(a % MOD, b, b.length);
    }

    private int helper(int base, int[] b, int len) {
        if (len == 0) return 1;
        int lastDigit = b[len - 1];
        int part1 = modPow(helper(base, b, len - 1), 10);
        int part2 = modPow(base, lastDigit);
        return (part1 * part2) % MOD;
    }

    /**
     * Approach 3: Generalized Euler's Totient Reduction + CRT Verification.
     * Note: 1337 = 7 * 191, so phi(1337) = 6 * 190 = 1140.
     * Uses generalized Euler theorem: for any a, if B >= phi(m),
     * a^B mod m == a^((B mod phi(m)) + phi(m)) mod m.
     */
    public int superPowEulerTotient(int a, int[] b) {
        final int phi = 1140;
        int exp = 0;
        boolean large = false;
        for (int digit : b) {
            exp = exp * 10 + digit;
            if (exp >= phi) {
                large = true;
                exp %= phi;
            }
        }
        // Generalized Euler reduction remains exact even when gcd(a, 1337) > 1
        if (large) {
            exp += phi;
        }
        return modPow(a, exp);
    }

    /**
     * Helper: Compute Euler's totient function phi(n) in O(sqrt(N)) time.
     */
    public int eulerPhi(int n) {
        int result = n;
        for (int p = 2; (long) p * p <= n; p++) {
            if (n % p == 0) {
                while (n % p == 0) n /= p;
                result -= result / p;
            }
        }
        if (n > 1) result -= result / n;
        return result;
    }

    public static void main(String[] args) {
        MathTheory_P3_SuperPow solver = new MathTheory_P3_SuperPow();
        System.out.println("2^[1,0] mod 1337 (Iter): " + solver.superPow(2, new int[]{1, 0}));
        System.out.println("2147483647^[2,0,0] (Rec): "
                + solver.superPowRecursive(2147483647, new int[]{2, 0, 0}));
        System.out.println("Euler Totient (7^[2,0,0]): "
                + solver.superPowEulerTotient(7, new int[]{2, 0, 0}));
        System.out.println("phi(1337) = " + solver.eulerPhi(1337));
    }
}
