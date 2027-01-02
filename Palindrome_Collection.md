# Palindrome Algorithms, Manacher & String DP Study Guide

A structured 5-problem collection mastering center-expansion, Manacher's `O(N)` linear symmetry reflection, DP-precomputed backtracking, greedy mismatch skipping, and interval edit invariance in Java.

## Complexity & Pattern Matrix

| Problem | Pattern | Time | Space |
|---|---|---|---|
| [5. Longest Palindromic Substring](https://leetcode.com/problems/longest-palindromic-substring/) | Expand Centers / Manacher `O(N)` / 2D DP | `O(N)` / `O(N^2)` | `O(N)` / `O(1)` |
| [647. Palindromic Substrings](https://leetcode.com/problems/palindromic-substrings/) | Center Count / Manacher `(p[i] + 1) / 2` | `O(N)` / `O(N^2)` | `O(N)` / `O(1)` |
| [131. Palindrome Partitioning](https://leetcode.com/problems/palindrome-partitioning/) | `O(N^2)` Table Precompute + Backtracking | `O(N * 2^N)` | `O(N^2)` |
| [680. Valid Palindrome II](https://leetcode.com/problems/valid-palindrome-ii/) | Greedy Two-Pointer 1-Skip / K-Pal DP | `O(N)` | `O(1)` |
| [1312. Minimum Insertions Palindrome](https://leetcode.com/problems/minimum-insertion-steps-to-make-a-string-palindrome/) | 1D Rolling Interval DP / `N - LPS` | `O(N^2)` | `O(N)` |

## Key Mental Models

1. **Manacher's Sentinel Unification (LC 5, LC 647):** Inserting `#` between characters turns every even palindrome (`abba` -> `#a#b#b#a#`) into an odd palindrome centered on `#`, while boundary guards `^` and `$` eliminate index-bounds branching inside expansion loops.
2. **Duality Between Deletion and Insertion Count (LC 1216, LC 1312):** Both minimum insertions AND minimum deletions needed to make `s` palindromic equal `N - LPS(s)` (`N - LCS(s, reverse(s))`), because every unmatched character needs either deletion or a mirrored partner inserted.
3. **Precompute `isPal[i][j]` Before Backtracking (LC 131):** Evaluating `s.charAt(i) == s.charAt(j) && (j - i <= 2 || isPal[i+1][j-1])` upfront avoids repeatedly scanning substrings along exponential DFS paths and unlocks `O(N^2)` min-cut DP cleanly.
4. **Greedy First-Mismatch Splitting (LC 680):** Outer matching characters never help by being skipped. At the *very first* mismatch `(l, r)`, either `s[l]` or `s[r]` MUST be deleted, so testing both strict inner slices once settles feasibility in `O(N)` time and `O(1)` space.
