# Sliding Window & Two Pointers Collection (5 Classic Problems)

A structured collection of 5 foundational sliding window and two-pointer problems in Java covering variable-size windows, monotonic deques, and inward greedy pointers.

## Problem Index & Complexity Matrix

| # | Problem | Solution File | Core Pattern | Time | Space |
|---|---|---|---|---|---|
| **P1** | [3. Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) | [`Window_P1_LongestSubstringWithoutRepeating.java`](./Window_P1_LongestSubstringWithoutRepeating/Window_P1_LongestSubstringWithoutRepeating.java) | Index-Jump Window, ASCII Array | $O(N)$ | $O(1)$ |
| **P2** | [76. Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) | [`Window_P2_MinimumWindowSubstring.java`](./Window_P2_MinimumWindowSubstring/Window_P2_MinimumWindowSubstring.java) | Deficit Counter, Filtered Window | $O(\|S\|+\|T\|)$ | $O(\|T\|)$ |
| **P3** | [239. Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum/) | [`Window_P3_SlidingWindowMaximum.java`](./Window_P3_SlidingWindowMaximum/Window_P3_SlidingWindowMaximum.java) | Monotonic Deque, Block DP | $O(N)$ | $O(K)$ |
| **P4** | [11. Container With Most Water](https://leetcode.com/problems/container-with-most-water/) | [`Window_P4_ContainerWithMostWater.java`](./Window_P4_ContainerWithMostWater/Window_P4_ContainerWithMostWater.java) | Inward Greedy Two Pointers | $O(N)$ | $O(1)$ |
| **P5** | [42. Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/) | [`Window_P5_TrappingRainWater.java`](./Window_P5_TrappingRainWater/Window_P5_TrappingRainWater.java) | Two Pointers, Prefix/Suffix, Stack | $O(N)$ | $O(1)$ |

## Pattern Breakdown & Study Notes

1. **Monotonic Left Jumps (LC 3)**:
   - Update `left = Math.max(left, lastSeen.get(ch) + 1)` so stale characters outside the active window never pull `left` backward.
2. **Expand-Until-Valid, Shrink-While-Valid (LC 76)**:
   - Track exact deficit with a `missing` counter so validity checks run in $O(1)$ without scanning the frequency table.
3. **Monotonic Queue Extremes (LC 239)**:
   - Evict out-of-window indices from the front and dominated smaller values from the back so the deque head always holds the window maximum.
4. **Eliminating Suboptimal Pairs (LC 11)**:
   - Advancing the taller boundary shrinks width without raising the bottleneck height, so moving the shorter pointer is always safe.
5. **Local Bottleneck Guarantees (LC 42)**:
   - Whenever `height[left] < height[right]`, `leftMax` strictly bounds the trapped water at `left` regardless of taller peaks further right.
