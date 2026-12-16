package MathTheory_P2_CountPrimes;

import java.util.*;

/**
 * LeetCode 204: Count Primes
 * Return the number of prime numbers strictly less than a non-negative integer n.
 */
public class MathTheory_P2_CountPrimes {

    /**
     * Approach 1: Classic Sieve of Eratosthenes.
     * Starts marking composites at i * i with step i.
     * Time Complexity: O(N log log N), Space Complexity: O(N).
     */
    public int countPrimes(int n) {
        if (n <= 2) return 0;
        boolean[] isComposite = new boolean[n];

        for (int i = 2; (long) i * i < n; i++) {
            if (!isComposite[i]) {
                for (int multiple = i * i; multiple < n; multiple += i) {
                    isComposite[multiple] = true;
                }
            }
        }

        int primes = 0;
        for (int i = 2; i < n; i++) {
            if (!isComposite[i]) primes++;
        }
        return primes;
    }
}
