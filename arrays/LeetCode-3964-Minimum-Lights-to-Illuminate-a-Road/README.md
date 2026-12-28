# Minimum Lights to Illuminate a Road

Problem link: https://leetcode.com/problems/minimum-lights-to-illuminate-a-road/

Difficulty: Medium

Problem Type: Arrays

Pattern: Arrays (Difference Array and Greedy)

Time Complexity: O(n)

Space Complexity: O(n)

## The question, in plain words

A road has positions numbered 0 to n - 1, where n is the number of positions. The array called lights describes bulbs that are already on the road. If lights[i] is a positive number v, there is a working bulb at position i and it lights every position from i - v to i + v, without going past either end of the road. If lights[i] is 0, there is no working bulb at position i. A position is called visible when at least one bulb lights it. We may add new bulbs at any positions. An added bulb lights its own position and the one position on each side of it, so it lights up to three positions. The goal is to add the smallest possible number of new bulbs so that every position on the road becomes visible, and to return that number.

## Watch the workflow

![Animated workflow](workflow.gif)

## Instructions, step by step

1. First, work out which positions the existing bulbs already light. Marking every lit position one by one could take too long when a bulb lights a very long stretch, so use a difference array. A difference array is a helper array where you only mark where a lit stretch starts and where it ends: add 1 at the start position, and subtract 1 at the position just after the end. Later, a running total across this helper tells you how many existing bulbs light each position.
2. Walk along the road from left to right, keeping that running total. If the total is above 0, the position is already lit, so simply move on.
3. When you reach the first dark position, some added bulb has to light it. The best spot for that bulb is one step to the right of the dark position, because then the bulb lights the dark position plus the next two positions, which is the most new ground a single added bulb can cover. Putting it any further left would waste its light on positions you have already passed. Making the best local choice like this, and never undoing it, is called a greedy choice.
4. Count that added bulb, then jump ahead past the three positions it lights and keep walking.
5. Every time you meet another dark position, repeat the same greedy placement. When you reach the end of the road, the count of added bulbs is the answer, and it is the smallest possible because each bulb was placed to cover as much new ground as it could.

## Flowchart

```mermaid
flowchart TD
    A[Start with the lights array] --> B[Mark where each existing bulb starts and stops lighting]
    B --> C[Walk from left to right keeping a running count of lighting bulbs]
    C --> D{Is this position already lit?}
    D -->|Yes| E[Move to the next position]
    E --> C
    D -->|No| F[Add one bulb one step to the right so it lights this and the next two positions]
    F --> G[Count the bulb and jump past the positions it lights]
    G --> H{Reached the end of the road?}
    H -->|No| C
    H -->|Yes| I[Return the number of added bulbs]
```

## The answer

For the sample lights = [0, 0, 0, 0], no existing bulb lights anything, so all four positions start dark. The first dark position is 0, so we add a bulb at position 1, which lights positions 0, 1, and 2. Position 3 is still dark, so we add a second bulb at position 3, which lights positions 2 and 3. Every position is now lit, and no single added bulb could light all four positions because one added bulb lights at most three. So the answer is 2.

Full accepted Java code:

```java
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);
                diff[l]++;
                diff[r + 1]--;
            }
        }
        int ans = 0, cover = 0, i = 0;
        while (i < n) {
            cover += diff[i];
            if (cover > 0) { i++; continue; }
            ans++;
            for (int k = 0; k < 3 && i < n; k++) {
                if (k > 0) cover += diff[i];
                i++;
            }
        }
        return ans;
    }
}
```

Code files: [Java](LeetCode-3964-Minimum-Lights-to-Illuminate-a-Road.java) · [Python](leetcode_3964_minimum_lights_to_illuminate_a_road.py)
