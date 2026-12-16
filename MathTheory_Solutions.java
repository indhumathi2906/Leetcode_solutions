import java.util.*;

/**
 * Combined Master Java File: Math, Number Theory & Modular Arithmetic Series
 * Covers LC 50 (Pow(x, n)), LC 204 (Count Primes), LC 372 (Super Pow),
 * LC 166 (Fraction to Recurring Decimal), and LC 149 (Max Points on a Line).
 */
public class MathTheory_Solutions {

    // 1. LC 50: Pow(x, n)
    public static double myPow(double x, int n) {
        long exp = n;
        if (exp < 0) {
            x = 1.0 / x;
            exp = -exp;
        }
        double res = 1.0;
        while (exp > 0) {
            if ((exp & 1L) == 1L) res *= x;
            x *= x;
            exp >>= 1;
        }
        return res;
    }

    // 2. LC 204: Count Primes (Sieve of Eratosthenes)
    public static int countPrimes(int n) {
        if (n <= 2) return 0;
        boolean[] comp = new boolean[n];
        for (int i = 2; (long) i * i < n; i++) {
            if (!comp[i]) {
                for (int m = i * i; m < n; m += i) comp[m] = true;
            }
        }
        int cnt = 0;
        for (int i = 2; i < n; i++) if (!comp[i]) cnt++;
        return cnt;
    }

    // 3. LC 372: Super Pow (mod 1337)
    public static int superPow(int a, int[] b) {
        int res = 1;
        a %= 1337;
        for (int d : b) {
            res = (modPow(res, 10, 1337) * modPow(a, d, 1337)) % 1337;
        }
        return res;
    }

    private static int modPow(int base, int exp, int mod) {
        int res = 1;
        base %= mod;
        while (exp > 0) {
            if ((exp & 1) == 1) res = (res * base) % mod;
            base = (base * base) % mod;
            exp >>= 1;
        }
        return res;
    }
}
