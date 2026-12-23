# Expression Parsing, Recursive Descent & Calculators Study Guide

A focused 5-problem collection mastering bracket scope stacks, `O(1)`-space operator precedence parsing, recursive descent index cursors, and backward multiplier scans in Java.

## Complexity & Pattern Matrix

| Problem | Pattern | Time | Space |
|---|---|---|---|
| [224. Basic Calculator](https://leetcode.com/problems/basic-calculator/) | Parenthesis Sum/Sign Stack / Recursive Descent | `O(N)` | `O(Depth)` |
| [227. Basic Calculator II](https://leetcode.com/problems/basic-calculator-ii/) | `O(1)` `lastTerm` Precedence Accumulator | `O(N)` | `O(1)` |
| [394. Decode String](https://leetcode.com/problems/decode-string/) | Dual Count/Builder Stacks / Cursor DFS | `O(OutputLen)` | `O(Depth + Out)` |
| [726. Number of Atoms](https://leetcode.com/problems/number-of-atoms/) | Scope Map Stack / `O(N)` Backward Mult Scan | `O(N + A log A)` | `O(N)` |
| [385. Mini Parser](https://leetcode.com/problems/mini-parser/) | Bracket-Scope Stack / Cursor Deserializer | `O(N)` | `O(Depth)` |
