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
