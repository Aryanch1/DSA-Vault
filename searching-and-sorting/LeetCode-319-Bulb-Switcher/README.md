# LeetCode 319. Bulb Switcher

Problem link: https://leetcode.com/problems/bulb-switcher/

Difficulty: Medium
Problem Type: Searching and Sorting
Pattern: Perfect Squares (Math)
Time Complexity: O(1), because the answer is one square root calculation, no matter how large n is.
Space Complexity: O(1), because we store only the single answer number.

## The question, in plain words

Goal in one line: count how many bulbs are still on after n rounds of toggling.

There are n bulbs in a row, and every bulb starts off. Toggling a bulb means flipping it: off becomes on, and on becomes off. In round 1, every bulb is toggled. In round 2, every second bulb is toggled. In round 3, every third bulb is toggled. This continues until round n, which toggles only the last bulb. We must return how many bulbs are on at the end. n can be as large as 1000000000, so simulating every round on every bulb would be far too slow.

## Watch the workflow

![Workflow animation](workflow.gif)

## Instructions, step by step

1. Look at one bulb, say bulb number k. It is toggled in exactly those rounds whose round number divides k with no remainder. Those round numbers are the divisors of k, so the bulb is toggled once per divisor.
2. The bulb starts off, and every toggle flips it, so it ends on only if it was toggled an odd number of times.
3. Divisors usually come in pairs. For bulb 12 the divisors are 1 and 12, 2 and 6, 3 and 4: three pairs, six divisors, an even count, so bulb 12 ends off.
4. A perfect square is the one exception. Bulb 9 has divisors 1, 3, and 9, because 3 times 3 is 9 and the middle divisor pairs with itself. That is an odd count, so bulb 9 ends on.
5. Therefore the bulbs left on are exactly the perfect squares up to n: 1, 4, 9, 16, and so on.
6. Count those squares by taking the square root of n and dropping the decimal part. For n = 10 the square root is about 3.16, so there are 3 squares (1, 4, 9) and 3 bulbs on.

## Flowchart

```mermaid
flowchart TD
    A[Start with n bulbs, all off] --> B[Bulb k is toggled once per divisor of k]
    B --> C{Is the divisor count odd?}
    C -->|Only for perfect squares| D[That bulb ends on]
    C -->|For every other bulb| E[That bulb ends off]
    D --> F[Count the perfect squares up to n]
    E --> F
    F --> G[Return the whole part of the square root of n]
```

## The answer

Worked sample: n = 3, and the expected answer is 1. Round 1 turns all three bulbs on: on, on, on. Round 2 toggles bulb 2: on, off, on. Round 3 toggles bulb 3: on, off, off. Only bulb 1 is on, so the answer is 1. The perfect square rule agrees: the only perfect square up to 3 is 1, and the whole part of the square root of 3 is 1. The other samples also match: n = 0 gives 0, and n = 1 gives 1.

Full accepted Java code:

```java
class Solution {
    public int bulbSwitch(int n) {
        return (int) Math.sqrt(n);
    }
}
```

Code files in this folder: [LeetCode-319-Bulb-Switcher.java](LeetCode-319-Bulb-Switcher.java) and [leetcode_319_bulb_switcher.py](leetcode_319_bulb_switcher.py), plus the animation [workflow.gif](workflow.gif).
