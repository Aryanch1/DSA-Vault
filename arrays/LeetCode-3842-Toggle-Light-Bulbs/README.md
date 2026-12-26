# LeetCode 3842. Toggle Light Bulbs

Problem link: https://leetcode.com/problems/toggle-light-bulbs/

Difficulty: Easy
Problem Type: Arrays
Pattern: Parity Toggle (Boolean Array)
Time Complexity: O(n + 100), because we read each of the n toggle instructions once and then scan the fixed 100 bulbs once to collect the ones that are on.
Space Complexity: O(100), because we keep one true-or-false value for each of the 100 bulbs, plus the answer list.

## The question, in plain words

Goal in one line: after flipping the named bulbs, list the bulbs that are on, smallest number first.

There are 100 light bulbs, numbered 1 to 100, and every bulb starts off. Toggling a bulb means flipping it: off becomes on, and on becomes off. The input array named bulbs is a list of instructions, read from left to right; each number says which bulb to flip next. The same bulb can be named many times. At the end, return the numbers of the bulbs that are on, in increasing order. If no bulb is on, return an empty list. The input has between 1 and 100 numbers, and each number is between 1 and 100.

## Watch the workflow

![Workflow animation](workflow.gif)

## Instructions, step by step

1. Make a row of 100 switches, one for each bulb number, and set every switch to off. We use positions 1 to 100 of the row so a bulb number is also its position, which keeps the code simple.
2. Read the instruction list from left to right. For each number, flip that bulb's switch: if it was off it becomes on, and if it was on it becomes off. Flipping twice cancels out, so only whether a bulb was named an odd or even number of times matters.
3. After all instructions, walk through bulb numbers 1, 2, 3, up to 100 in order. Because we walk in increasing order, the answer list is automatically sorted, smallest first, with no extra sorting step.
4. Add every bulb whose switch is on to the answer list, then return that list.

## Flowchart

```mermaid
flowchart TD
    A[Start: 100 bulbs, all off] --> B[Read the next instruction number]
    B --> C[Flip that bulb: off to on, or on to off]
    C --> D{More instructions left?}
    D -->|Yes| B
    D -->|No| E[Scan bulbs 1 to 100 in order]
    E --> F{Is this bulb on?}
    F -->|Yes| G[Add its number to the answer]
    F -->|No| H[Skip it]
    G --> I{More bulbs to scan?}
    H --> I
    I -->|Yes| E
    I -->|No| J[Return the answer list]
```

## The answer

Worked sample: bulbs = [10, 30, 20, 10], and the expected answer is [20, 30]. Bulb 10 is flipped on, bulb 30 is flipped on, bulb 20 is flipped on, then bulb 10 is flipped again, which turns it back off. So bulbs 20 and 30 are on, and scanning in increasing order gives [20, 30]. The other sample also matches: bulbs = [100, 100] flips bulb 100 on and then off again, so the answer is the empty list.

Full Java code (verified locally against both samples; LeetCode submission pending Google sign-in approval on 2026-12-26):

```java
class Solution {
    public List<Integer> toggleLightBulbs(int[] bulbs) {
        boolean[] on = new boolean[101];
        for (int b : bulbs) {
            on[b] = !on[b];
        }
        List<Integer> ans = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (on[i]) {
                ans.add(i);
            }
        }
        return ans;
    }
}
```

Code files in this folder: [LeetCode-3842-Toggle-Light-Bulbs.java](LeetCode-3842-Toggle-Light-Bulbs.java) and [leetcode_3842_toggle_light_bulbs.py](leetcode_3842_toggle_light_bulbs.py), plus the animation [workflow.gif](workflow.gif).
