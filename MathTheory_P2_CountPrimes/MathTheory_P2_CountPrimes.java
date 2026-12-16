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

    /**
     * Approach 2: Odd-Only Sieve (Cuts Memory & Inner-Loop Steps in Half).
     * Counts 2 separately and marks odd multiples starting at i * i with step 2 * i.
     */
    public int countPrimesOddSieve(int n) {
        if (n <= 2) return 0;
        boolean[] isComposite = new boolean[n];
        int count = n / 2;

        for (int i = 3; (long) i * i < n; i += 2) {
            if (!isComposite[i]) {
                // Odd * odd = odd; adding 2 * i skips all even numbers cleanly
                for (int m = i * i; m < n; m += 2 * i) {
                    if (!isComposite[m]) {
                        isComposite[m] = true;
                        count--;
                    }
                }
            }
        }
        return count;
    }

    /**
     * Approach 3: Euler's Linear Sieve + Smallest Prime Factor (SPF) Table.
     * Marks each composite exactly once via its smallest prime factor in O(N) time.
     */
    public int countPrimesLinearSieve(int n) {
        if (n <= 2) return 0;
        int[] spf = new int[n];
        List<Integer> primes = new ArrayList<>();

        for (int i = 2; i < n; i++) {
            if (spf[i] == 0) {
                spf[i] = i;
                primes.add(i);
            }
            for (int p : primes) {
                long next = (long) i * p;
                // Stop at p == spf[i] so every composite is touched exclusively by its smallest prime factor
                if (p > spf[i] || next >= n) break;
                spf[(int) next] = p;
            }
        }
        return primes.size();
    }

    /**
     * Helper: Factorize x > 1 into primes using Trial Division up to sqrt(x).
     */
    public List<Integer> primeFactors(int x) {
        List<Integer> factors = new ArrayList<>();
        for (int p = 2; (long) p * p <= x; p++) {
            while (x % p == 0) {
                factors.add(p);
                x /= p;
            }
        }
        if (x > 1) factors.add(x);
        return factors;
    }

    public static void main(String[] args) {
        MathTheory_P2_CountPrimes solver = new MathTheory_P2_CountPrimes();
        System.out.println("Primes < 10 (Sieve): " + solver.countPrimes(10));
        System.out.println("Primes < 100 (Odd Sieve): " + solver.countPrimesOddSieve(100));
        System.out.println("Primes < 100 (Linear Sieve): " + solver.countPrimesLinearSieve(100));
        System.out.println("Factors of 360: " + solver.primeFactors(360));
    }
}
