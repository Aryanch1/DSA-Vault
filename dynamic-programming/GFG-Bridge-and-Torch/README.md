# GeeksforGeeks. Bridge and Torch

Problem link: https://www.geeksforgeeks.org/problems/bridge-and-torch-problem/1

Difficulty: Medium
Problem Type: Dynamic Programming
Pattern: Sorting plus Dynamic Programming (cheaper of ferry vs shuttle)
Time Complexity: O(n log n), because sorting the crossing times dominates; the build-up loop itself is a single linear pass.
Space Complexity: O(1) extra space beyond the sorted array, because only two running answers are kept.

## The question, in plain words

Goal in one line: get everyone across the bridge in the smallest possible total time, when only one torch exists and it must be carried back for the next crossing.

A group of people stands on one side of a bridge at night. Each person needs their own number of minutes to cross, and all these times are different. The bridge can hold at most two people at a time, and nobody may cross without the torch, so every crossing carries the torch to the other side. When two people cross together, they walk at the slower person's pace, meaning the crossing takes the larger of their two times. If people are still waiting on the starting side, someone must bring the torch back, and that return trip also costs time. The question asks for the minimum total time, counting every forward crossing and every return, until everyone is on the far side.

## Watch the workflow

![Workflow animation](workflow.gif)

## Instructions, step by step

1. Sort the crossing times from fastest to slowest. After sorting, the two fastest people sit at the front of the list and the slowest people at the back, and every good plan is described using just these people.
2. Settle the tiny groups directly. One person crosses alone in their own time. Two people cross together at the slower pace. Three people cost fastest plus second fastest plus slowest: the two fastest cross, the fastest brings the torch back, then the fastest escorts the slowest across.
3. For a bigger group, focus on the slowest person still waiting. That person must cross exactly once in any sensible plan, and there are only two sensible ways to make it happen, described in the next two steps.
4. Option A, the ferry: the fastest person escorts the slowest person across, then returns with the torch. This costs slowest plus fastest, and afterwards one fewer person still needs to cross, with the torch back at the start.
5. Option B, the shuttle: the two fastest cross together, the fastest returns, the two slowest cross together so the second slowest person rides inside the slowest person's time for free, and the second fastest returns with the torch. This costs second fastest plus fastest plus slowest plus second fastest, and afterwards two fewer people still need to cross.
6. Build the answer from small groups upward: the best time for a group is the cheaper of option A (using the best time for one fewer person) and option B (using the best time for two fewer people). Reusing answers for smaller groups like this is called dynamic programming. Only the last two answers are ever needed, so keep just two variables.
7. Return the best time computed for the full group.

## Flowchart

```mermaid
flowchart TD
    A[Start: read all crossing times] --> B[Sort fastest to slowest]
    B --> C{How many people?}
    C -- One --> D[Answer is that person's time]
    C -- Two --> E[Answer is the slower time]
    C -- Three --> F[Answer is fastest plus second fastest plus slowest]
    C -- Four or more --> G[Build up group by group from 4 to n]
    G --> H[Option A ferry: best for one fewer, plus fastest, plus slowest]
    G --> I[Option B shuttle: best for two fewer, plus fastest, plus twice second fastest, plus slowest]
    H --> J[Keep the cheaper option as the best for this group size]
    I --> J
    J --> K{Full group reached?}
    K -- No --> G
    K -- Yes --> L[Return the best time for the full group]
```

## The answer

Worked sample: times = [1, 2, 5, 8]. The two fastest are 1 and 2, the two slowest are 5 and 8. Option B, the shuttle, wins: 1 and 2 cross taking 2 minutes, 1 returns taking 1 minute, 5 and 8 cross together taking 8 minutes (5 rides for free inside 8), 2 returns taking 2 minutes, and finally 1 and 2 cross taking 2 minutes. The total is 2 + 1 + 8 + 2 + 2 = 15 minutes, matching the sample output. Sending the fastest person back and forth as an escort for everyone would cost 17 minutes instead, which is why comparing both options matters.

Full Java code:

```java
class Solution {
    public int minTime(int[] times) {
        java.util.Arrays.sort(times);
        int n = times.length;
        if (n == 1) return times[0];
        if (n == 2) return times[1];
        long dpPrev2 = times[1];
        long dpPrev1 = (long) times[0] + times[1] + times[2];
        if (n == 3) return (int) dpPrev1;
        for (int i = 4; i <= n; i++) {
            long ferry = dpPrev1 + times[0] + times[i - 1];
            long shuttle = dpPrev2 + times[0] + 2L * times[1] + times[i - 1];
            long cur = Math.min(ferry, shuttle);
            dpPrev2 = dpPrev1;
            dpPrev1 = cur;
        }
        return (int) dpPrev1;
    }
}
```

Code files in this folder: [GFG-Bridge-and-Torch.java](GFG-Bridge-and-Torch.java), plus the animation [workflow.gif](workflow.gif).
