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

    // 4. LC 166: Fraction to Recurring Decimal
    public static String fractionToDecimal(int numerator, int denominator) {
        if (numerator == 0) return "0";
        StringBuilder sb = new StringBuilder();
        if ((numerator < 0) ^ (denominator < 0)) sb.append('-');
        long num = Math.abs((long) numerator), den = Math.abs((long) denominator);
        sb.append(num / den);
        long rem = num % den;
        if (rem == 0) return sb.toString();
        sb.append('.');
        Map<Long, Integer> seen = new HashMap<>();
        while (rem != 0) {
            Integer pos = seen.get(rem);
            if (pos != null) {
                sb.insert((int) pos, '(');
                sb.append(')');
                break;
            }
            seen.put(rem, sb.length());
            rem *= 10;
            sb.append(rem / den);
            rem %= den;
        }
        return sb.toString();
    }

    // 5. LC 149: Max Points on a Line
    public static int maxPoints(int[][] points) {
        int n = points.length;
        if (n <= 2) return n;
        int best = 2;
        for (int i = 0; i < n; i++) {
            Map<Long, Integer> slopes = new HashMap<>();
            int local = 0;
            for (int j = i + 1; j < n; j++) {
                int dx = points[j][0] - points[i][0];
                int dy = points[j][1] - points[i][1];
                int g = gcd(Math.abs(dx), Math.abs(dy));
                dx /= g;
                dy /= g;
                if (dx < 0 || (dx == 0 && dy < 0)) {
                    dx = -dx;
                    dy = -dy;
                }
                long key = (((long) dy) << 32) ^ (dx & 0xffffffffL);
                local = Math.max(local, slopes.merge(key, 1, Integer::sum));
            }
            best = Math.max(best, local + 1);
        }
        return best;
    }

    private static int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    public static void main(String[] args) {
        System.out.println("Pow(2, 10): " + myPow(2.0, 10));
        System.out.println("Count Primes < 20: " + countPrimes(20));
        System.out.println("Super Pow (2^[1,0]): " + superPow(2, new int[]{1, 0}));
        System.out.println("Fraction (4/333): " + fractionToDecimal(4, 333));
        System.out.println("Max Points: " + maxPoints(new int[][]{{1, 1}, {2, 2}, {3, 3}}));
    }
}
