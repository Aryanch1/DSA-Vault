# Sum of Subarray Ranges

Problem link: https://www.geeksforgeeks.org/problems/sum-of-subarray-ranges--102202/1

Difficulty: Medium

Problem Type: Stacks and Queues

Pattern: Stacks and Queues (Monotonic Stack)

Time Complexity: O(n)

Space Complexity: O(n)

## The question, in plain words

You are given an array, which is a list of numbers in order. A subarray is any continuous slice of that list, such as the first two numbers or the middle three numbers, always keeping the original order and never skipping a number. For each subarray, its range means its largest number minus its smallest number. A subarray with only one number has a range of 0, because its largest and smallest numbers are the same. The goal is to add up the ranges of every possible subarray and return that total.

## Watch the workflow

![Animated workflow](workflow.gif)

## Instructions, step by step

1. Notice that the total we want can be split into two easier totals: the sum of the largest number of every subarray, minus the sum of the smallest number of every subarray. This works because each subarray contributes largest minus smallest, and addition can be regrouped.
2. Now count, for each position in the array, in how many subarrays that position's value is the largest. A value stops being the largest as soon as the subarray grows to include a bigger value, so find how far left and how far right you can extend from that position before meeting a bigger value. The number of subarrays where it is the largest is the number of left choices multiplied by the number of right choices.
3. Finding those borders one position at a time by scanning outward would be too slow. Instead use a monotonic stack. A stack is a list where you only add and remove at the top, like a pile of plates. Monotonic means the values kept in it stay in order, here decreasing, so the nearest bigger value for each position is always visible at the top. One left to right pass with this stack finds every border.
4. Repeat the same idea for the smallest value, this time keeping the stack in increasing order, and subtract those contributions from the total.
5. When two values are equal, use a strict comparison on one side and a non-strict comparison on the other side. This makes sure every subarray is counted exactly once, never twice and never missed.
6. The final total is the sum of all subarray ranges, so return it.

## Flowchart

```mermaid
flowchart TD
    A[Start with the array] --> B[Pass one: use a decreasing stack to find where each value stops being the largest]
    B --> C[Add value times left choices times right choices to the total]
    C --> D[Pass two: use an increasing stack to find where each value stops being the smallest]
    D --> E[Subtract value times left choices times right choices from the total]
    E --> F[Return the total as the sum of all subarray ranges]
```

## The answer

For the sample arr = [1, 2, 3], the subarrays and their ranges are: [1] gives 0, [2] gives 0, [3] gives 0, [1, 2] gives 2 - 1 = 1, [2, 3] gives 3 - 2 = 1, and [1, 2, 3] gives 3 - 1 = 2. Adding them gives 0 + 0 + 0 + 1 + 1 + 2 = 4. The stack method reaches the same total without listing every subarray: the largest values of all subarrays add up to 1 + 2 + 3 + 2 + 3 + 3 = 14, the smallest values add up to 1 + 2 + 3 + 1 + 2 + 1 = 10, and 14 - 10 = 4. So the answer is 4.

Full accepted Java code:

```java
class Solution {
    public int subarrayRanges(int[] arr) {
        int n = arr.length;
        long total = 0;
        int[] stack = new int[n + 1];
        int top = -1;
        for (int i = 0; i <= n; i++) {
            while (top >= 0 && (i == n || arr[stack[top]] < arr[i])) {
                int j = stack[top--];
                int left = top >= 0 ? stack[top] : -1;
                total += (long) arr[j] * (j - left) * (i - j);
            }
            stack[++top] = i;
        }
        top = -1;
        for (int i = 0; i <= n; i++) {
            while (top >= 0 && (i == n || arr[stack[top]] > arr[i])) {
                int j = stack[top--];
                int left = top >= 0 ? stack[top] : -1;
                total -= (long) arr[j] * (j - left) * (i - j);
            }
            stack[++top] = i;
        }
        return (int) total;
    }
}
```

Code files: [Java](GFG-Sum-of-Subarray-Ranges.java)
