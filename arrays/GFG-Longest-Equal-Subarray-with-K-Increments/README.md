# GeeksforGeeks. Longest Equal Subarray with K Increments

Problem link: https://www.geeksforgeeks.org/problems/longest-equal-subarray-with-at-most-k-increments/1

Difficulty: Medium
Problem Type: Arrays
Pattern: Sliding Window with Monotonic Deque
Time Complexity: O(n), where n is the array length, because each position enters and leaves the window and the deque at most once.
Space Complexity: O(n) in the worst case, because the deque can hold many positions when the array is decreasing.

## The question, in plain words

Goal in one line: find the longest unbroken piece of the array that can be made all equal with at most k single step increases in total.

A subarray is one unbroken piece of the array, taken in order. One increment raises any one number by 1, and the same number may be raised many times, but the total number of increments across the whole piece must not exceed k. Numbers can never go down. We return the length of the longest piece that fits this budget. The array can have up to 100000 numbers, each up to 1000000000, and k can be up to 1000000000.

## Watch the workflow

![Workflow animation](workflow.gif)

## Instructions, step by step

1. For any piece, the cheapest value to make everything equal to is the biggest number already in the piece, because numbers can only climb and the biggest one needs no climbing.
2. The cost of a piece is therefore: length times the biggest number, minus the sum of the numbers. That difference is exactly the total climbing distance.
3. Slide a window across the array. The window is the current piece, with a left edge and a right edge. Move the right edge one step at a time and add each new number to the running sum.
4. Track the biggest number in the window with a deque, which is a queue you can add to and remove from at both ends. Keep positions in it from biggest value to smallest, so the front position always holds the window maximum. When a new number arrives, drop smaller positions from the back because they can never be the maximum while this bigger number is in the window.
5. Compute the window cost with the formula from step 2. While the cost is more than k, move the left edge one step forward: subtract the leaving number from the sum, and remove it from the deque front if it was the maximum. Shrinking can only lower the cost, so this stops with an affordable window.
6. The window is now affordable, so if its length beats the best length recorded so far, save it.
7. Continue until the right edge passes the last number, then return the best length.

## Flowchart

```mermaid
flowchart TD
    A[Start: empty window, sum 0, best 0] --> B[Move right edge one step, add number to sum]
    B --> C[Update deque so its front is the window maximum]
    C --> D{Is length times maximum minus sum more than k?}
    D -->|Yes| E[Move left edge forward, remove that number]
    E --> D
    D -->|No| F[Record window length if it is the best so far]
    F --> G{Are there more numbers?}
    G -->|Yes| B
    G -->|No| H[Return the best length]
```

## The answer

Worked sample: arr = [2, 4, 8, 5, 9, 6] and k = 6, and the expected answer is 3. The piece [8, 5, 9] has biggest number 9, so its cost is 3 times 9 minus (8 + 5 + 9) = 27 minus 22 = 5 increments: raise 8 once and 5 four times to reach [9, 9, 9]. That fits the budget of 6. No piece of length 4 fits: for example [8, 5, 9, 6] costs 4 times 9 minus 28 = 8, which is over budget. So the longest affordable length is 3, matching the sample. The other samples give 3 for [2, 2, 4] with k = 10 and 2 for [1, 2, 3, 4] with k = 2.

Full accepted Java code:

```java
class Solution {
    public int longestEqualK(int[] arr, int k) {
        ArrayDeque<Integer> dq = new ArrayDeque<>();
        long sum = 0;
        int left = 0, best = 0;
        for (int right = 0; right < arr.length; right++) {
            sum += arr[right];
            while (!dq.isEmpty() && arr[dq.peekLast()] <= arr[right]) dq.pollLast();
            dq.offerLast(right);
            while ((long) (right - left + 1) * arr[dq.peekFirst()] - sum > k) {
                sum -= arr[left];
                if (dq.peekFirst() == left) dq.pollFirst();
                left++;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
```

Code files in this folder: [GFG-Longest-Equal-Subarray-with-K-Increments.java](GFG-Longest-Equal-Subarray-with-K-Increments.java), plus the animation [workflow.gif](workflow.gif).
