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
}
