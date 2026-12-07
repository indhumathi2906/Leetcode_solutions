# Backtracking & Recursion Collection (5 Classic Problems)

A structured collection of 5 essential backtracking problems in Java covering power-set generation, pruned combination reuse, permutation ordering, bitmask N-Queens, and grid path search.

## Problem Index & Complexity Matrix

| # | Problem | Solution File | Core Pattern | Time | Space |
|---|---|---|---|---|---|
| **P1** | [78. Subsets](https://leetcode.com/problems/subsets/) | [`Backtrack_P1_Subsets.java`](./Backtrack_P1_Subsets/Backtrack_P1_Subsets.java) | DFS Branching, Iterative Cascade, Bitmask | $O(N \cdot 2^N)$ | $O(N)$ |
| **P2** | [39. Combination Sum](https://leetcode.com/problems/combination-sum/) | [`Backtrack_P2_CombinationSum.java`](./Backtrack_P2_CombinationSum/Backtrack_P2_CombinationSum.java) | Sorted Pruning, Reuse Index | $O(N^{T/M+1})$ | $O(T/M)$ |
| **P3** | [46. Permutations](https://leetcode.com/problems/permutations/) | [`Backtrack_P3_Permutations.java`](./Backtrack_P3_Permutations/Backtrack_P3_Permutations.java) | Used-Flag DFS, Swap DFS, Iterative | $O(N \cdot N!)$ | $O(N)$ |
| **P4** | [51. N-Queens](https://leetcode.com/problems/n-queens/) | [`Backtrack_P4_NQueens.java`](./Backtrack_P4_NQueens/Backtrack_P4_NQueens.java) | Diagonal Arrays, Bitmask Shifts | $O(N!)$ | $O(N)$ |
| **P5** | [79. Word Search](https://leetcode.com/problems/word-search/) | [`Backtrack_P5_WordSearch.java`](./Backtrack_P5_WordSearch/Backtrack_P5_WordSearch.java) | In-Place Grid DFS, Endpoint Reversal | $O(M \cdot N \cdot 3^L)$ | $O(L)$ |
