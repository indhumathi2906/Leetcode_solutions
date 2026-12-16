# Math, Number Theory & Modular Arithmetic Study Guide

A structured 5-problem collection mastering binary exponentiation, prime sieves, Euler's totient theorem, repeating decimal cycle detection, and exact rational geometry in Java.

## Complexity & Pattern Matrix

| Problem | Pattern | Time | Space |
|---|---|---|---|
| [50. Pow(x, n)](https://leetcode.com/problems/powx-n/) | Iterative & Recursive Binary Exponentiation | `O(log \|N\|)` | `O(1)` |
| [204. Count Primes](https://leetcode.com/problems/count-primes/) | Eratosthenes / Odd / Euler Linear Sieve | `O(N log log N)` / `O(N)` | `O(N)` |
| [372. Super Pow](https://leetcode.com/problems/super-pow/) | Horner Base-10 ModPow / Euler Totient | `O(len(b))` | `O(1)` |
| [166. Fraction to Recurring Decimal](https://leetcode.com/problems/fraction-to-recurring-decimal/) | Remainder HashMap Cycle Detection | `O(denom)` | `O(denom)` |
| [149. Max Points on a Line](https://leetcode.com/problems/max-points-on-a-line/) | GCD-Normalized Rational Slopes | `O(N^2)` | `O(N)` |

## Key Mental Models

1. **Always Widen Before Negation / Multiplication:** Converting `int` to `long` prior to `Math.abs()` or `-n` eliminates silent `Integer.MIN_VALUE` overflow traps in `Pow(x, n)` and `Fraction to Recurring Decimal`.
2. **Euler's Linear Sieve:** Iterating sorted primes `p <= spf[i]` guarantees each composite integer `i * p` is marked once by its smallest prime factor, reducing time from `O(N log log N)` to `O(N)`.
3. **Generalized Euler Totient Reduction:** Because `1337 = 7 * 191`, `phi(1337) = 1140`. Even when `gcd(a, 1337) != 1`, reducing exponents `>= phi` to `(B mod phi) + phi` remains exact.
4. **Never Use `double` for Geometric Slopes:** Dividing `(dy / gcd, dx / gcd)` and normalizing sign (`dx > 0`, or `dx == 0 && dy > 0`) turns rational slopes into collision-free integer pairs.
