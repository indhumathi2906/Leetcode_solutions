# 2D Matrix & Prefix Sum Collection (5 Classic Problems)

A structured collection of 5 essential matrix transformation and prefix-computation problems in Java.

## Problem Index & Complexity Matrix

| # | Problem | Solution File | Core Pattern | Time | Space |
|---|---|---|---|---|---|
| **P1** | [48. Rotate Image](https://leetcode.com/problems/rotate-image/) | [`MatrixPrefix_P1_RotateImage.java`](./MatrixPrefix_P1_RotateImage/MatrixPrefix_P1_RotateImage.java) | Transpose + Reverse, 4-Way Ring | $O(N^2)$ | $O(1)$ |
| **P2** | [54. Spiral Matrix](https://leetcode.com/problems/spiral-matrix/) | [`MatrixPrefix_P2_SpiralMatrix.java`](./MatrixPrefix_P2_SpiralMatrix/MatrixPrefix_P2_SpiralMatrix.java) | Boundary Shrink, Direction Simulation | $O(M \cdot N)$ | $O(1)$ |
| **P3** | [73. Set Matrix Zeroes](https://leetcode.com/problems/set-matrix-zeroes/) | [`MatrixPrefix_P3_SetMatrixZeroes.java`](./MatrixPrefix_P3_SetMatrixZeroes/MatrixPrefix_P3_SetMatrixZeroes.java) | Row-0/Col-0 Markers, Boolean Arrays | $O(M \cdot N)$ | $O(1)$ |
| **P4** | [560. Subarray Sum Equals K](https://leetcode.com/problems/subarray-sum-equals-k/) | [`MatrixPrefix_P4_SubarraySumEqualsK.java`](./MatrixPrefix_P4_SubarraySumEqualsK/MatrixPrefix_P4_SubarraySumEqualsK.java) | Prefix Frequency HashMap | $O(N)$ | $O(N)$ |
| **P5** | [238. Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | [`MatrixPrefix_P5_ProductOfArrayExceptSelf.java`](./MatrixPrefix_P5_ProductOfArrayExceptSelf/MatrixPrefix_P5_ProductOfArrayExceptSelf.java) | Prefix/Suffix Sweeps | $O(N)$ | $O(1)$ |

## Pattern Breakdown & Study Notes

1. **Algebraic Matrix Symmetries (LC 48)**:
   - Clockwise 90-degree rotation equals transposing across the main diagonal followed by reversing every row.
2. **Boundary Guards on Non-Square Grids (LC 54)**:
   - Always check `top <= bottom` and `left <= right` before scanning the bottom row and left column on rectangular matrices.
3. **Sentinel Overlap Avoidance (LC 73)**:
   - Keep `firstRowZero` and `firstColZero` flags separate so `matrix[0][0]` does not conflate row 0 with column 0.
4. **Prefix Complement Lookup Ordering (LC 560)**:
   - Query `prefixSum - k` in the map *before* adding `prefixSum` so empty subarrays are never double-counted when `k == 0`.
5. **Division-Free Prefix & Suffix Products (LC 238)**:
   - Multiplying left prefix products and right suffix products handles arbitrary zeroes cleanly without division.
