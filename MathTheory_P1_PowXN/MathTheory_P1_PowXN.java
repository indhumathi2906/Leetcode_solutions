package MathTheory_P1_PowXN;

/**
 * LeetCode 50: Pow(x, n)
 * Implement pow(x, n), which computes x raised to the integer power n.
 */
public class MathTheory_P1_PowXN {

    public double myPow(double x, int n) {
        if (n == 0 || x == 1.0) return 1.0;
        long exp = n;
        if (exp < 0) {
            x = 1.0 / x;
            exp = -exp;
        }
        return x;
    }
}
