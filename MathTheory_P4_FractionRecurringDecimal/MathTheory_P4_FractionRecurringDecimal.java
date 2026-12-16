package MathTheory_P4_FractionRecurringDecimal;

import java.util.*;

/**
 * LeetCode 166: Fraction to Recurring Decimal
 * Return the decimal representation of numerator / denominator, enclosing
 * any repeating fractional cycle in parentheses.
 */
public class MathTheory_P4_FractionRecurringDecimal {

    /**
     * Approach 1: Long Division + HashMap Remainder Cycle Detection.
     * Promotes to 64-bit long before abs() to avoid Integer.MIN_VALUE overflow.
     * Time & Space Complexity: O(denominator) bounded by cycle length.
     */
    public String fractionToDecimal(int numerator, int denominator) {
        if (numerator == 0) return "0";

        StringBuilder sb = new StringBuilder();
        // XOR checks whether numerator and denominator carry opposite signs
        if ((numerator < 0) ^ (denominator < 0)) {
            sb.append('-');
        }

        long num = Math.abs((long) numerator);
        long den = Math.abs((long) denominator);
        sb.append(num / den);

        long rem = num % den;
        if (rem == 0) {
            return sb.toString();
        }

        sb.append('.');
        Map<Long, Integer> remIndex = new HashMap<>();
        while (rem != 0) {
            Integer cycleStart = remIndex.get(rem);
            if (cycleStart != null) {
                sb.insert((int) cycleStart, '(');
                sb.append(')');
                break;
            }
            remIndex.put(rem, sb.length());
            rem *= 10;
            sb.append(rem / den);
            rem %= den;
        }
        return sb.toString();
    }

    /**
     * Approach 2: Reduced Fraction via GCD + Two-Phase Exact Cycle Finder.
     * Removes factors of 2 and 5 first to distinguish terminating decimals upfront.
     */
    public String fractionToDecimalReduced(int numerator, int denominator) {
        if (numerator == 0) return "0";
        StringBuilder sb = new StringBuilder();
        if ((numerator < 0) ^ (denominator < 0)) sb.append('-');

        long num = Math.abs((long) numerator);
        long den = Math.abs((long) denominator);
        long g = gcd(num, den);
        num /= g;
        den /= g;

        sb.append(num / den);
        long rem = num % den;
        if (rem == 0) return sb.toString();

        sb.append('.');
        long stripped = den;
        while (stripped % 2 == 0) stripped /= 2;
        while (stripped % 5 == 0) stripped /= 5;

        if (stripped == 1) {
            while (rem != 0) {
                rem *= 10;
                sb.append(rem / den);
                rem %= den;
            }
            return sb.toString();
        }

        Map<Long, Integer> seen = new HashMap<>();
        while (rem != 0) {
            if (seen.containsKey(rem)) {
                sb.insert(seen.get(rem), "(");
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

    private long gcd(long a, long b) {
        while (b != 0) {
            long t = a % b;
            a = b;
            b = t;
        }
        return a;
    }

    /**
     * Approach 3: Floyd's Cycle Detection Variant for Fractional Remainder Sequence.
     * Computes repeating period length in O(1) memory before formatting.
     */
    public int repeatingCycleLength(int numerator, int denominator) {
        long num = Math.abs((long) numerator);
        long den = Math.abs((long) denominator);
        long g = gcd(num, den);
        den /= g;
        while (den % 2 == 0) den /= 2;
        while (den % 5 == 0) den /= 5;
        if (den == 1) return 0;

        long rem = 10 % den;
        int len = 1;
        // Multiplicative order of 10 modulo den' equals exact decimal period length
        while (rem != 1) {
            rem = (rem * 10) % den;
            len++;
        }
        return len;
    }

    /**
     * Helper: Determine whether reduced fraction a / b terminates in base 10.
     */
    public boolean isTerminatingDecimal(int numerator, int denominator) {
        return repeatingCycleLength(numerator, denominator) == 0;
    }

    public static void main(String[] args) {
        MathTheory_P4_FractionRecurringDecimal solver =
                new MathTheory_P4_FractionRecurringDecimal();
        System.out.println("4 / 333: " + solver.fractionToDecimal(4, 333));
        System.out.println("-1 / -2147483648: "
                + solver.fractionToDecimal(Integer.MIN_VALUE, -1));
        System.out.println("1 / 6 (Reduced): " + solver.fractionToDecimalReduced(1, 6));
        System.out.println("Cycle len of 1/7: " + solver.repeatingCycleLength(1, 7)
                + ", Terminates(3/8): " + solver.isTerminatingDecimal(3, 8));
    }
}
