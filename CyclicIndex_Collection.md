# Cyclic Sort, Pigeonhole & In-Place Indexing Study Guide

A structured 5-problem collection mastering `O(1)`-space array-as-hash-table encodings, Floyd functional-graph cycle detection, and permutation cycle decomposition in Java.

## Complexity & Pattern Matrix

| Problem | Pattern | Time | Extra Space |
|---|---|---|---|
| [41. First Missing Positive](https://leetcode.com/problems/first-missing-positive/) | Cyclic Home Swap (`v -> v - 1`) / Sign Marking | `O(N)` | `O(1)` |
| [287. Find the Duplicate Number](https://leetcode.com/problems/find-the-duplicate-number/) | Floyd's Cycle Entry / Pigeonhole BS | `O(N)` | `O(1)` |
| [442. Find All Duplicates in an Array](https://leetcode.com/problems/find-all-duplicates-in-an-array/) | In-Place Sign Flipping / Modulo Offset | `O(N)` | `O(1)` |
| [448. Find All Disappeared Numbers](https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/) | In-Place Negation / Cyclic Placement | `O(N)` | `O(1)` |
| [765. Couples Holding Hands](https://leetcode.com/problems/couples-holding-hands/) | Greedy `x ^ 1` Index Swap / DSU Cycles | `O(N)` | `O(N)` |

## Key Mental Models

1. **Array-as-Index-Map Without Extra Memory (LC 41, 442, 448):** When values lie in `[1..N]`, the index itself (`val - 1`) encodes bucket membership. Either:
   - **Swap in-place** (`while (nums[i] != nums[nums[i] - 1]) swap(...)`) until each distinct value occupies its home slot.
   - **Negate signs** (`nums[abs(x) - 1] *= -1`) or **add `(N + 1)`** (`nums[(x - 1) % (N + 1)] += N + 1`) to track multiplicity without overwriting unread magnitudes.
2. **Read-Only Duplicate Detection (LC 287):** When mutating input is forbidden, interpret `i -> nums[i]` as a functional graph of `N + 1` nodes pointing into `[1..N]`. Any repeated value creates a rho-shaped cycle whose entry point is the duplicate.
3. **Permutation Cycle Swap Theorem (LC 765):** A cycle of length `K` across misplaced couples always resolves in `K - 1` swaps (`minSwaps = N - cycleCount`), and greedy local swaps (`partner = x ^ 1`) achieve the exact minimum because every swap immediately fixes at least one couple.
