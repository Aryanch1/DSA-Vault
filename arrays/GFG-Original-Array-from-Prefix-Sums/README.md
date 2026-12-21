# GeeksforGeeks Original Array from Prefix Sums

Problem link: https://www.geeksforgeeks.org/problems/original-array-from-prefix-sums/1

Difficulty: Easy
Problem Type: Arrays
Pattern: Prefix sums, recovering each element as the difference of neighbouring prefix sums
Time Complexity: O(n), one pass over the array
Space Complexity: O(1) extra space apart from the returned array

## The question, in plain words

A prefix sum is a running total. If the original array is [1, 2, 3, 4], its prefix sums are [1, 3, 6, 10], because the first total is just 1, the second is 1 + 2 = 3, the third is 1 + 2 + 3 = 6, and the fourth is 1 + 2 + 3 + 4 = 10.

You are given only the prefix sums, in an array called presum[]. The question asks you to rebuild and return the original array arr[] that produced those running totals.

## Watch the workflow

![Animated workflow](workflow.gif)

## Instructions, step by step

1. Goal in plain words: given the running totals, recover the original numbers that were added up.
2. The first running total contains only the first original number, so arr[0] is exactly presum[0]. Nothing needs to be subtracted.
3. Each later running total is the previous running total plus exactly one new original number. For example, the total of the first three numbers equals the total of the first two numbers plus the third number.
4. Because of that, each original number can be recovered by subtraction: arr[i] = presum[i] - presum[i - 1]. The part shared by both totals cancels out, leaving only the new number. This works even with negative numbers, because subtraction undoes addition exactly.
5. Walk through presum[] once from left to right, apply that subtraction at every position, and collect the recovered numbers in order. That list is the original array.
6. Sample check: presum is [1, 3, 6, 10]. arr[0] = 1, arr[1] = 3 - 1 = 2, arr[2] = 6 - 3 = 3, arr[3] = 10 - 6 = 4, giving [1, 2, 3, 4], which matches the sample.

## Flowchart

```mermaid
flowchart TD
    A[Goal: rebuild the original array from its running totals] --> B[arr of position 0 is presum of position 0]
    B --> C[Move to the next position i]
    C --> D{Is there a next position?}
    D -->|Yes| E[arr at i equals presum at i minus presum at i minus 1]
    E --> C
    D -->|No| F[Return the rebuilt array]
```

## The answer

For the sample presum = [1, 3, 6, 10]: the first original number is 1. The second is 3 - 1 = 2, because the total grew from 1 to 3. The third is 6 - 3 = 3, and the fourth is 10 - 6 = 4. So the original array is [1, 2, 3, 4], and indeed its running totals are 1, 1 + 2 = 3, 1 + 2 + 3 = 6 and 1 + 2 + 3 + 4 = 10.

```java
class Solution {
    public ArrayList<Integer> decodeArray(int[] presum) {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(presum[0]);
        for (int i = 1; i < presum.length; i++) {
            arr.add(presum[i] - presum[i - 1]);
        }
        return arr;
    }
}
```

Code files in this folder:
- [Java solution](GFG-Original-Array-from-Prefix-Sums.java)
