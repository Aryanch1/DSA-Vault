# LeetCode 2104. Sum of Subarray Ranges

Problem link: https://leetcode.com/problems/sum-of-subarray-ranges/

Difficulty: Medium
Problem Type: Stacks and Queues
Pattern: Monotonic stack contribution counting (sum of subarray maximums minus sum of subarray minimums)
Time Complexity: O(n) where n is the number of elements in the array
Space Complexity: O(n) for the left distance, right distance, and stack arrays

## The question, in plain words

You are given an array called nums, which is an ordered list of numbers. A subarray is a non-empty piece of the list made of neighbouring elements, taken in order, with nothing skipped. The range of one subarray means its largest element minus its smallest element. The question asks: look at every possible subarray, work out its range, and add all those ranges together. Return that one total. A subarray with only one element has range zero, because its largest and smallest are the same number.

## Watch the workflow

![Animated workflow](workflow.gif)

## Instructions, step by step

1. Goal in plain words: add up (largest minus smallest) over every neighbouring piece of the array, without listing every piece one by one.
2. Split the total into two easier totals. The answer equals (the sum of the largest element of every subarray) minus (the sum of the smallest element of every subarray). This works because each subarray contributes its largest once and its smallest once, with a minus sign on the smallest.
3. Now count, for each position in the array, in how many subarrays that element is the chosen largest element. Its contribution is its value multiplied by that count. Choosing one owner for ties matters: when equal largest values appear, exactly one of them must own each subarray, or the same subarray would be counted twice.
4. To find the count, find how far the element can stretch to the left before meeting a larger-or-equal element that would take over as largest, and how far it can stretch to the right before meeting a strictly larger element. Any choice of left edge inside the left stretch and any choice of right edge inside the right stretch gives a subarray where this element is the chosen largest, so the count is left distance multiplied by right distance.
5. Finding those stretch limits for every element is done with a monotonic stack, which is a stack (a last in, first out pile) kept in sorted order. Walking left to right, pop smaller elements off the stack because the current element blocks them from stretching further right; the element left on top is the nearest larger-or-equal neighbour on the left. Walking right to left the same way finds the nearest strictly larger neighbour on the right.
6. Repeat the same counting for smallest elements, with the comparisons flipped: stretch left until a smaller-or-equal element, and stretch right until a strictly smaller element.
7. Subtract the smallest total from the largest total. Use a long (a 64 bit whole number) for the totals, because values up to a billion multiplied by many subarrays overflow a normal int.
8. Sample check: nums is [1, 2, 3]. Largest contributions are 1, 4, and 9, totalling 14. Smallest contributions are 3, 4, and 3, totalling 10. The answer is 14 minus 10, which is 4, matching the sample.

## Flowchart

```mermaid
flowchart TD
    A[Goal: sum of largest minus smallest over all subarrays] --> B[Split into sum of maximums minus sum of minimums]
    B --> C[Walk left to right with a monotonic stack]
    C --> D[Record how far each element stretches left as the chosen extreme]
    D --> E[Walk right to left with the stack]
    E --> F[Record how far each element stretches right]
    F --> G[Contribution of an element is value times left distance times right distance]
    G --> H{Done for both maximums and minimums?}
    H -->|No| C
    H -->|Yes| I[Return maximum total minus minimum total]
```

## The answer

For the sample nums = [1, 2, 3]: the subarrays and ranges are [1] gives 0, [2] gives 0, [3] gives 0, [1, 2] gives 1, [2, 3] gives 1, and [1, 2, 3] gives 2, totalling 4. The counting method reaches the same total faster: as a largest element, 1 owns 1 subarray, 2 owns 2 subarrays, and 3 owns 3 subarrays, giving 1 + 4 + 9 = 14. As a smallest element, 1 owns 3 subarrays, 2 owns 2, and 3 owns 1, giving 3 + 4 + 3 = 10. The answer is 14 - 10 = 4.

```java
import java.util.*;

class Solution {
    public long subArrayRanges(int[] nums) {
        return sumOfExtremes(nums, true) - sumOfExtremes(nums, false);
    }

    private long sumOfExtremes(int[] nums, boolean wantMax) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && (wantMax ? nums[stack.peek()] < nums[i]
                                                : nums[stack.peek()] > nums[i])) {
                stack.pop();
            }
            left[i] = stack.isEmpty() ? i + 1 : i - stack.peek();
            stack.push(i);
        }
        stack.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && (wantMax ? nums[stack.peek()] <= nums[i]
                                                : nums[stack.peek()] >= nums[i])) {
                stack.pop();
            }
            right[i] = stack.isEmpty() ? n - i : stack.peek() - i;
            stack.push(i);
        }
        long total = 0;
        for (int i = 0; i < n; i++) {
            total += (long) nums[i] * left[i] * right[i];
        }
        return total;
    }
}
```

Code files in this folder:
- [Java solution](LeetCode-2104-Sum-of-Subarray-Ranges.java)
- [Python solution](leetcode_2104_sum_of_subarray_ranges.py)
