# Tries & Bit Manipulation Collection (5 Classic Problems)

A structured collection of 5 foundational prefix-tree and bitwise problems in Java covering Trie design, Trie-pruned grid search, bitwise XOR tries, bit-count DP, and mod-3 state machines.

## Problem Index & Complexity Matrix

| # | Problem | Solution File | Core Pattern | Time | Space |
|---|---|---|---|---|---|
| **P1** | [208. Implement Trie (Prefix Tree)](https://leetcode.com/problems/implement-trie-prefix-tree/) | [`TrieBit_P1_ImplementTrie.java`](./TrieBit_P1_ImplementTrie/TrieBit_P1_ImplementTrie.java) | Array Trie, Map Trie, Wildcard | $O(L)$ | $O(\Sigma \cdot N)$ |
| **P2** | [212. Word Search II](https://leetcode.com/problems/word-search-ii/) | [`TrieBit_P2_WordSearchII.java`](./TrieBit_P2_WordSearchII/TrieBit_P2_WordSearchII.java) | Trie-Guided DFS, Leaf Pruning | $O(M \cdot N \cdot 3^L)$ | $O(\text{Chars})$ |
| **P3** | [421. Maximum XOR of Two Numbers](https://leetcode.com/problems/maximum-xor-of-two-numbers-in-an-array/) | [`TrieBit_P3_MaximumXOROfTwoNumbers.java`](./TrieBit_P3_MaximumXOROfTwoNumbers/TrieBit_P3_MaximumXOROfTwoNumbers.java) | Bitwise Trie, Prefix HashSet | $O(32 N)$ | $O(32 N)$ / $O(N)$ |
| **P4** | [338. Counting Bits](https://leetcode.com/problems/counting-bits/) | [`TrieBit_P4_CountingBits.java`](./TrieBit_P4_CountingBits/TrieBit_P4_CountingBits.java) | Shift DP, Kernighan DP, MSB Offset | $O(N)$ | $O(N)$ |
| **P5** | [137. Single Number II](https://leetcode.com/problems/single-number-ii/) | [`TrieBit_P5_SingleNumberII.java`](./TrieBit_P5_SingleNumberII/TrieBit_P5_SingleNumberII.java) | Mod-3 Bit State Machine, Bit Sum | $O(N)$ | $O(1)$ |
