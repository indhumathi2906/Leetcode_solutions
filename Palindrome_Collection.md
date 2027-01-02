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
