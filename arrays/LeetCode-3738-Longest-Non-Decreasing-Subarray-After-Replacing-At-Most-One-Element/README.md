# 3738. Longest Non-Decreasing Subarray After Replacing at Most One Element

Problem link: https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/description/?envType=daily-question&envId=2026-12-16

Difficulty: Medium
Problem Type: Arrays
Pattern: Prefix and suffix non-decreasing run lengths, try replacing each position
Time O(n), Space O(n)

## The question, in plain words

You are given a list of numbers. You may replace at most one number with any value you like (or replace none). After that, find the longest stretch of neighboring numbers that never goes down as you read left to right. "Non-decreasing" means each next number is the same as or bigger than the one before it, for example 1, 2, 3, 3. Return the length of that longest stretch.

## Watch the workflow

workflow.gif pending — a step-by-step animation will be added here later.

## Instructions, step by step

1. For each position, work out how long the never-going-down stretch ending there is. This is the "prefix" (left-side) run length: if the previous number is less than or equal to this one, the stretch grows by one; otherwise it restarts at one. Why: this tells us how much good stretch we can keep on the left of any replaced spot.
2. Do the same from right to left to get the "suffix" (right-side) run length starting at each position. Why: this tells us how much good stretch we can keep on the right of a replaced spot.
3. Start the answer with the best stretch that needs no replacement at all.
4. Try replacing each position one at a time. Look at the good stretch just before it (left) and just after it (right).
5. If there is no left side, no right side, or the number before the replaced spot is less than or equal to the number after it, then one replacement value can sit between them without breaking the order, so left + 1 + right is possible. Why: we can pick a value between the two neighbors.
6. Otherwise the left neighbor is bigger than the right neighbor, so no single value can fit between both; we can only join the replacement to one side, giving the better of left + 1 and 1 + right.
7. Keep the biggest length seen and return it (never more than the whole array length).

## Flowchart

```mermaid
flowchart TD
    A[Read the array nums] --> B[Compute prefix run lengths left to right]
    B --> C[Compute suffix run lengths right to left]
    C --> D[Answer starts as best run with no replacement]
    D --> E[Try replacing each position i]
    E --> F{Can one value fit between left and right neighbors?}
    F -- Yes --> G[Candidate = left + 1 + right]
    F -- No --> H[Candidate = better of left + 1 and 1 + right]
    G --> I[Keep the largest candidate]
    H --> I
    I --> J[Return the answer]
```

## The answer

Worked sample: [1, 2, 3, 1, 2] -> 4. Replace the 1 at index 3 with 3. The stretch becomes 1, 2, 3, 3, which never goes down, so length 4 works. Length 5 is impossible: the 3 before the replaced spot and the 2 after it cannot both fit around one replacement, because any value that is at least 3 (to follow the 3) is bigger than 2 (so it cannot come before the 2), and any value at most 2 cannot follow the 3.

Full accepted Java code:

```java
class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] pre = new int[n];
        int[] suf = new int[n];
        for (int i = 0; i < n; i++) {
            pre[i] = (i > 0 && nums[i - 1] <= nums[i]) ? pre[i - 1] + 1 : 1;
        }
        for (int i = n - 1; i >= 0; i--) {
            suf[i] = (i + 1 < n && nums[i] <= nums[i + 1]) ? suf[i + 1] + 1 : 1;
        }
        int ans = 0;
        for (int v : pre) ans = Math.max(ans, v);
        for (int i = 0; i < n; i++) {
            int left = i > 0 ? pre[i - 1] : 0;
            int right = i + 1 < n ? suf[i + 1] : 0;
            if (left == 0 || right == 0 || nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, left + 1 + right);
            } else {
                ans = Math.max(ans, Math.max(left + 1, 1 + right));
            }
        }
        return Math.min(ans, n);
    }
}
```

Code files:

- [Java solution](LeetCode-3738-Longest-Non-Decreasing-Subarray-After-Replacing-At-Most-One-Element.java)
- [Python solution](leetcode_3738_longest_non_decreasing_subarray_after_replacing_at_most_one_element.py)
