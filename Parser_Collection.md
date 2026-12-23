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

## Key Mental Models

1. **Scope Push/Pop Template (LC 224, LC 394, LC 726, LC 385):** Whenever hitting an opening delimiter (`(` or `[`), save the active accumulator (sum, sign, multiplier, `StringBuilder`, or `Map`) onto a stack and reset a fresh local accumulator. On closing delimiter, combine the finished inner accumulator with the popped outer parent.
2. **Eliminating Stack for Precedence Without Parentheses (LC 227):** Maintaining just `result` + `lastTerm` defers `+` and `-` commits by one term while immediately folding `*` and `/` onto `lastTerm`.
3. **End-of-String Number Flush:** Always process trailing digits cleanly—either via `i == n - 1` inside a token boundary trigger or a final `result += sign * num` after the loop.
4. **Right-to-Left Scope Multipliers (LC 726):** Because chemical multipliers follow `)` rather than preceding `(`, scanning right-to-left yields exact nested multipliers in `O(N)` time with zero intermediate map merges.
