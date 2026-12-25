# LeetCode 672. Bulb Switcher II

Problem link: https://leetcode.com/problems/bulb-switcher-ii/

Difficulty: Medium
Problem Type: graphs
Pattern: State search (breadth-first style set of reachable states) with bit masks
Time complexity: O(presses)
Space complexity: O(1)

Status on 2026-12-25: solution prepared and checked by hand against all samples; LeetCode submission is pending because Google sign-in needed phone approval (prompt 47) during this run.

## The question, in plain words

There are n bulbs, all on at the start. Four buttons flip (toggle: on becomes off, off becomes on) chosen bulbs: all bulbs, even-numbered bulbs, odd-numbered bulbs, or bulbs 1, 4, 7, and so on. You must press exactly `presses` buttons in total. How many different final on/off patterns can you get?

## Watch the workflow

Workflow GIF pending: `workflow.gif` is not present yet, so there is nothing to embed today.

## Instructions, step by step

1. Notice the button patterns repeat every 6 bulbs, because even/odd repeats every 2 and 1, 4, 7 repeats every 3, and 6 is the first number that fits both. So only the first 6 bulbs (or fewer) decide the whole pattern.
2. Write each button as a mask, meaning a row of bits (0/1 flags) marking which of those bulbs it flips.
3. Start with one state (one pattern): all bulbs on.
4. For each press, try all four buttons on every pattern found so far. Flipping is XOR, which toggles exactly the bits marked in the mask.
5. Keep only different patterns in a set, so duplicates are counted once.
6. After exactly `presses` rounds, the size of the set is the answer.

## Flowchart

```mermaid
flowchart TD
    A[Start: all bulbs on] --> B[Keep only first 6 bulbs]
    B --> C[Make 4 button masks]
    C --> D{More presses left?}
    D -->|Yes| E[Try each button on each pattern]
    E --> F[Keep different patterns only]
    F --> D
    D -->|No| G[Answer: how many patterns]
```

## The answer

Worked sample: n = 2, presses = 1. Start with both bulbs on: on-on. The four buttons give off-off, on-off, off-on, and off-on again. The last one repeats, so there are 3 different patterns. That matches the sample output 3. The other samples also check by hand: n = 1, presses = 1 gives 2, and n = 3, presses = 1 gives 4.

Full Java solution (prepared for submission; see status note above):

```java
import java.util.HashSet;
import java.util.Set;

class Solution {
    public int flipLights(int n, int presses) {
        int m = Math.min(n, 6);
        int[] masks = new int[4];
        for (int i = 1; i <= m; i++) {
            int bit = 1 << (i - 1);
            masks[0] |= bit;
            if (i % 2 == 0) masks[1] |= bit;
            if (i % 2 == 1) masks[2] |= bit;
            if ((i - 1) % 3 == 0) masks[3] |= bit;
        }
        Set<Integer> current = new HashSet<>();
        current.add((1 << m) - 1);
        for (int p = 0; p < presses; p++) {
            Set<Integer> next = new HashSet<>();
            for (int state : current) {
                for (int mask : masks) next.add(state ^ mask);
            }
            current = next;
        }
        return current.size();
    }
}
```

Code files in this folder: [LeetCode-672-Bulb-Switcher-II.java](LeetCode-672-Bulb-Switcher-II.java) and [leetcode_672_bulb_switcher_ii.py](leetcode_672_bulb_switcher_ii.py).
