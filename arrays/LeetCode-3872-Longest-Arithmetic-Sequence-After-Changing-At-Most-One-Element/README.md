# LeetCode 3872. Longest Arithmetic Sequence After Changing At Most One Element

Problem link: https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/

Difficulty: Medium
Problem Type: Arrays
Pattern: Left and right arithmetic runs, bridge one changed element
Time Complexity: O(n)
Space Complexity: O(n)

## The question, in plain words

Given an array of numbers, you may change at most one number to any whole number, then pick a continuous piece where every step changes by the same amount. Return the longest such piece you can get. Arithmetic means each step adds the same amount. That amount is called the difference, and it can be positive, negative, or zero.

## Watch the workflow

![Animated workflow](workflow.gif)

## Instructions, step by step

1. Goal in plain words: find the longest evenly stepping continuous piece after changing at most one number.
2. An arithmetic piece means each step adds the same amount, called the difference. Example: 9, 7, 5 steps by minus 2 each time.
3. First record, for every position, how long the evenly stepping piece ending there is. This is the left run. Why: if the changed number sits right after it, this whole run can be reused.
4. Do the same from the right for pieces starting at each position. This is the right run.
5. Any existing evenly stepping piece can grow by one: change the neighbour next to it to continue the same step. So best run length plus one is always a candidate.
6. Now try every position as the one changed number in the middle. The numbers on both sides stay fixed, so the step is forced by either side.
7. The changed number can bridge the left run and the right run only when both sides use the same step and the fixed neighbours are exactly two steps apart, leaving room for the changed value in between.
8. Also check bridging a full run on one side with just one fixed number on the other side, using the same two steps apart test. Why: that single number may already fit the pattern once the middle is fixed.
9. Keep the largest length found, never larger than the whole array.
10. Sample check: 9, 7, 5, 10, 1. The left run 9, 7, 5 steps by minus 2, and 1 is two steps below 5, so changing 10 to 3 gives length 5. Submitted on LeetCode in Java.

## Flowchart

```mermaid
flowchart TD
    A[Start: read the array] --> B[Record the evenly stepping run ending at each position]
    B --> C[Record the evenly stepping run starting at each position]
    C --> D[Candidate: longest run plus one changed neighbour]
    D --> E[Try each middle position as the changed number]
    E --> F{Do both sides use the same step and sit two steps apart?}
    F -->|Yes| G[Bridge left run, changed number, and right run]
    F -->|No| H[Check a full run on one side with one fixed number on the other]
    G --> I[Keep the largest length found]
    H --> I
    I --> J{More middle positions?}
    J -->|Yes| E
    J -->|No| K[Return the largest length, capped at the array size]
```

## The answer

For the sample 9, 7, 5, 10, 1: the first three numbers step down by 2 each time, and the last number 1 is exactly where that pattern would land after one more step down from 3. So change 10 into 3. The whole array becomes 9, 7, 5, 3, 1, stepping by minus 2 every time, so the answer is 5.

```java
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 3) return n;
        int[] pref = new int[n];
        int[] suff = new int[n];
        pref[0] = 1;
        for (int i = 1; i < n; i++) {
            if (i >= 2 && nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                pref[i] = pref[i - 1] + 1;
            } else {
                pref[i] = 2;
            }
        }
        suff[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (i + 2 < n && nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                suff[i] = suff[i + 1] + 1;
            } else {
                suff[i] = 2;
            }
        }
        int ans = 3;
        for (int v : pref) ans = Math.max(ans, v + 1);
        for (int k = 1; k < n - 1; k++) {
            if (pref[k - 1] >= 2) {
                long d = (long) nums[k - 1] - nums[k - 2];
                if ((long) nums[k + 1] - nums[k - 1] == 2 * d) {
                    ans = Math.max(ans, pref[k - 1] + 2);
                }
            }
            if (suff[k + 1] >= 2) {
                long d = (long) nums[k + 2] - nums[k + 1];
                if ((long) nums[k + 1] - nums[k - 1] == 2 * d) {
                    ans = Math.max(ans, suff[k + 1] + 2);
                }
            }
            if (pref[k - 1] >= 2 && suff[k + 1] >= 2) {
                long dl = (long) nums[k - 1] - nums[k - 2];
                long dr = (long) nums[k + 2] - nums[k + 1];
                if (dl == dr && (long) nums[k + 1] - nums[k - 1] == 2 * dl) {
                    ans = Math.max(ans, pref[k - 1] + suff[k + 1] + 1);
                }
            }
        }
        return Math.min(n, ans);
    }
}
```

Code files in this folder:
- [Java solution](LeetCode-3872-Longest-Arithmetic-Sequence-After-Changing-At-Most-One-Element.java)
- [Python solution](leetcode_3872_longest_arithmetic_sequence_after_changing_at_most_one_element.py)
