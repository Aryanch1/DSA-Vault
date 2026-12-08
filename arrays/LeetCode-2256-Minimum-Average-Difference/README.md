# LeetCode 2256. Minimum Average Difference

https://leetcode.com/problems/minimum-average-difference/

Difficulty: Medium

Problem Type: Arrays

Pattern: Prefix Sum, One Pass Scan (keep a running total for the left part and get the right part by subtraction)

Time Complexity: O(n), where n is the length of the array, because the array is scanned twice at most (once for the total, once for the answer)

Space Complexity: O(1), because only the total, the running sum, the best difference and the best index are kept

## The question, in plain words

You are given a list of numbers. For each position in the list, split the list into two parts: the left part is everything from the start up to and including that position, and the right part is everything after it (the right part can be empty for the last position). Work out the average of each part, which means add its numbers and divide by how many numbers it has, rounding down to a whole number. The average of an empty part counts as 0. Take the difference between the two averages, ignoring any minus sign (this is called the absolute difference). Return the position whose difference is the smallest. If two positions tie, return the smaller position.

## Watch the workflow

![Animated workflow](workflow.gif)

## Instructions, step by step

1. Add up every number in the whole list once and remember this total sum.
2. Start a running sum for the left part at 0, a best (smallest) difference at a very large number, and a best position at 0.
3. Walk through the list from left to right. At each position, add that number to the running sum, so the running sum is now the sum of the left part.
4. The sum of the right part is the total sum minus the running sum, so it is known with no extra scanning.
5. The left average is the running sum divided by the number of items in the left part, using whole number division so the result rounds down. The right average is the right sum divided by the number of items in the right part, and it is 0 when the right part is empty.
6. The difference for this position is the larger average minus the smaller average (the absolute difference).
7. If this difference is strictly smaller than the best difference seen so far, remember it and remember this position. Strictly smaller matters: on a tie the earlier, smaller position stays the answer.
8. After the last position, return the remembered best position.

## Flowchart

```mermaid
flowchart TD
    A[START] --> B[Add up the whole array to get the total sum]
    B --> C[Move to the next position and add its number to the running left sum]
    C --> D[Right sum is total minus running sum]
    D --> E[Work out both rounded down averages and their absolute difference]
    E --> F{Is this difference strictly smaller than the best so far?}
    F -->|YES| G[Remember this difference and this position]
    F -->|NO| H[Keep the earlier best position]
    G --> I{Are there more positions?}
    H --> I
    I -->|YES| C
    I -->|NO| J[Return the remembered best position]
```

## The answer

Answer for the sample: nums = [2, 5, 3, 9, 5, 3]. At position 3 the left part is [2, 5, 3, 9], whose sum is 19 and whose rounded down average is 19 divided by 4, which is 4. The right part is [5, 3], whose sum is 8 and whose average is 8 divided by 2, which is 4. The absolute difference is 0, which is the smallest possible, so the answer is position 3.

The full accepted solution:

```java
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;
        for (int x : nums) total += x;
        long prefix = 0;
        long best = Long.MAX_VALUE;
        int ans = 0;
        for (int i = 0; i < n; i++) {
            prefix += nums[i];
            long left = prefix / (i + 1);
            long right = (i == n - 1) ? 0 : (total - prefix) / (n - i - 1);
            long diff = Math.abs(left - right);
            if (diff < best) {
                best = diff;
                ans = i;
            }
        }
        return ans;
    }
}
```

Code files: [Java](LeetCode-2256-Minimum-Average-Difference.java), [Python](leetcode_2256_minimum_average_difference.py)
