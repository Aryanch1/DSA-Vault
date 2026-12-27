# GeeksforGeeks. Lexicographically Largest Bitonic Sequence

Problem link: https://www.geeksforgeeks.org/problems/lexicographically-largest-bitonic-sequence--104046/1

Difficulty: Easy
Problem Type: Arrays
Pattern: Lexicographically Largest Bitonic Construction (peak placement)
Time Complexity: O(n), because each of the n answer elements is written exactly once.
Space Complexity: O(n), because the answer array holds n elements.

## The question, in plain words

Goal in one line: build the biggest possible mountain shaped sequence of length n using values from l to r, or return [-1] if it cannot be built.

A bitonic sequence is a mountain shape: it first strictly increases, reaches exactly one peak, which is its highest point, and then strictly decreases. Strictly means every step must really rise or really fall; equal neighbours are not allowed on either side. Both sides must contain at least two elements when the shared peak is counted, so the peak cannot sit at the very start or the very end. Every element must lie between l and r, including both ends of that range. Lexicographically largest means we compare two sequences from the first element onward, and the one whose first different element is bigger wins, so we want the first element as large as possible, then the second, and so on. Values may repeat across the two sides of the mountain, for example 9, 10, 9 is allowed.

## Watch the workflow

![Workflow animation](workflow.gif)

## Instructions, step by step

1. Count the available values: m = r - l + 1. Each side of the mountain changes strictly, so each side can contain at most m elements, and because the peak is shared the longest mountain has length 2 * m - 1. If n is larger than that, return [-1] because the mountain cannot fit in the value range.
2. Place the peak at r, the largest allowed value, because a higher peak lets every other element be as large as possible, which is what lexicographically largest asks for.
3. Place the peak as early as possible, at position p counting from 0, where p is the larger of 1 and n - m. The peak needs at least one element before it, and the decreasing side after the peak can hold at most m elements, so the peak cannot be earlier than n - m. An early peak makes the first element large.
4. Fill the increasing side with consecutive values ending at r: r - p, then r - p + 1, up to r. Consecutive values push the first element as high as it can go for that peak position.
5. Fill the decreasing side with r - 1, r - 2, and so on until the sequence has length n. Repeating values from the increasing side is allowed.

## Flowchart

```mermaid
flowchart TD
    A[Start: read n, l, r] --> B[Count values m = r - l + 1]
    B --> C{Is n more than 2 * m - 1?}
    C -->|Yes| D[Return -1: mountain cannot fit]
    C -->|No| E[Peak value is r, peak position p is the larger of 1 and n - m]
    E --> F[Fill increasing side: r - p up to r]
    F --> G[Fill decreasing side: r - 1, r - 2, and so on]
    G --> H[Return the sequence]
```

## The answer

Worked sample: n = 5, l = 3, r = 10, and the expected answer is [9, 10, 9, 8, 7]. There are m = 8 available values, so the longest mountain is 15 and length 5 fits easily. The peak value is 10 and the peak position is the larger of 1 and 5 - 8, which is 1, so the mountain is 9, 10 on the way up and 9, 8, 7 on the way down. The first element cannot be 10, because the peak needs an element before it, so 9 is the largest possible start. The other samples also match: n = 7, l = 2, r = 5 forces the peak to position 3 and gives [2, 3, 4, 5, 4, 3, 2], and n = 6, l = 1, r = 3 has only 3 values, so the longest mountain is 5 and the answer is [-1].

Full Java code (the exact code submitted on GeeksforGeeks):

```java
class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        long m = (long) r - l + 1;
        if (n > 2 * m - 1) {
            return new int[]{-1};
        }
        int p = (int) Math.max(1L, n - m);
        int[] ans = new int[n];
        for (int i = 0; i <= p; i++) {
            ans[i] = r - p + i;
        }
        for (int i = p + 1; i < n; i++) {
            ans[i] = r - (i - p);
        }
        return ans;
    }
}
```

Code files in this folder: [GFG-Lexicographically-Largest-Bitonic-Sequence.java](GFG-Lexicographically-Largest-Bitonic-Sequence.java), plus the animation [workflow.gif](workflow.gif).
