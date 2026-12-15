# String Matching, KMP & Rolling Hash Study Guide

A focused 5-problem collection mastering Knuth-Morris-Pratt (KMP) prefix-function failure links, Z-Algorithm linear pattern matching, and Rabin-Karp polynomial rolling hashes in Java.

## Complexity & Pattern Matrix

| Problem | Pattern | Time | Space |
|---|---|---|---|
| [28. Find First Occurrence](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/) | KMP / Rabin-Karp / Z-Algorithm | `O(N + M)` | `O(M)` / `O(1)` |
| [459. Repeated Substring Pattern](https://leetcode.com/problems/repeated-substring-pattern/) | KMP Period Border / `(s + s)` Trick | `O(N)` | `O(N)` |
| [214. Shortest Palindrome](https://leetcode.com/problems/shortest-palindrome/) | KMP `s + '#' + rev(s)` / Rolling Hash | `O(N)` | `O(N)` / `O(1)` |
| [1044. Longest Duplicate Substring](https://leetcode.com/problems/longest-duplicate-substring/) | Binary Search + Rolling Hash | `O(N log N)` | `O(N)` |
| [1392. Longest Happy Prefix](https://leetcode.com/problems/longest-happy-prefix/) | KMP `lps[n-1]` / Bidirectional Hash | `O(N)` | `O(N)` / `O(1)` |
