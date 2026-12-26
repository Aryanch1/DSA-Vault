# GeeksforGeeks. Minimum Deques to Sort Array

Problem link: https://www.geeksforgeeks.org/problems/minimum-deques-to-sort-an-array/1

Difficulty: Medium
Problem Type: Stacks and Queues
Pattern: Sorted-Order Positions (Valley Segments)
Time Complexity: O(n log n), because sorting the values once is the expensive step; every scan after that touches each element once.
Space Complexity: O(n), because we store the sorted copy, each value's rank, and each rank's position.

## The question, in plain words

Goal in one line: find the smallest number of deques that can hold the numbers so the deques join into one sorted list.

A deque is a row where you can add a new item at the front end or at the back end, but never in the middle. We read the input array from left to right. Each number must go to the front or the back of an existing deque, or start a brand new deque. Numbers never move after they are placed. At the end, every deque must read in increasing order, and placing the deques one after another in some order must give the whole array sorted. Return the smallest possible number of deques. All numbers are distinct, there can be up to 100000 of them, and each is between 0 and 1000000000.

## Watch the workflow

![Workflow animation](workflow.gif)

## Instructions, step by step

1. Sort a copy of the values. The deques placed one after another must form this sorted list, so each deque must hold one unbroken block of neighbouring values in sorted order. For example a deque cannot hold 0 and 4 while another deque holds 3, because the blocks would overlap when joined.
2. For each value, remember its rank, meaning its place in sorted order (smallest is rank 0), and its position, meaning where it appears in the original array. Now read the positions in rank order, smallest value first.
3. Inside one deque, numbers arrive in original order and each new number must be the new smallest or the new largest of that deque, because it is added at an end and the deque must stay increasing. So the first number to arrive in a deque sits somewhere in its block, and later arrivals spread outward to smaller and larger neighbours. That means the positions, read in rank order, first go down toward the earliest arrival and then go up: a valley shape, down then up, never up then down.
4. So the problem becomes: cut the positions list into the fewest valley-shaped pieces. Take the longest valley piece possible each time, because extending a piece can never hurt: whatever came after only gets shorter. A piece ends just before the first downward step that comes after an upward step.
5. Count the pieces. That count is the minimum number of deques.

## Flowchart

```mermaid
flowchart TD
    A[Sort the values to get ranks] --> B[Write each rank's original position, smallest value first]
    B --> C[Start a new piece, count one deque]
    C --> D[Walk right while positions go down, then up]
    D --> E{Downward step after an upward step?}
    E -->|Yes| F[End this piece before that step]
    E -->|No, list finished| G[Return the piece count]
    F --> C
```

## The answer

Worked sample: arr = [3, 6, 0, 9, 5, 4], and the expected answer is 2. Sorted values are [0, 3, 4, 5, 6, 9]. Their original positions, smallest first, are [2, 0, 5, 4, 1, 3]. The first piece can cover positions 2, 0, 5 (down, then up), but the next step down to 4 would break the valley, so piece one is values [0, 3, 4]. The remaining positions 4, 1, 3 go down then up, so piece two is values [5, 6, 9]. Two pieces means two deques: reading the input, 3 starts deque one, 0 goes to its front, 4 goes to its back, giving [0, 3, 4]; 6 starts deque two, 9 goes to its back, 5 goes to its front, giving [5, 6, 9]. Joined, they make [0, 3, 4, 5, 6, 9], sorted. The other sample also matches: [50, 45, 55, 60, 65, 40, 70, 35, 30, 75] has positions that go down then up in one valley, so the answer is 1.

Full Java code (verified locally against both samples; GeeksforGeeks submission pending Google sign-in approval on 2026-12-26, and the editor skeleton must be confirmed on the page before submitting):

```java
class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;
        int[] sorted = arr.clone();
        Arrays.sort(sorted);
        Map<Integer, Integer> rank = new HashMap<>();
        for (int i = 0; i < n; i++) {
            rank.put(sorted[i], i);
        }
        int[] pos = new int[n];
        for (int i = 0; i < n; i++) {
            pos[rank.get(arr[i])] = i;
        }
        int ans = 0;
        int i = 0;
        while (i < n) {
            ans++;
            boolean rising = false;
            int j = i;
            while (j + 1 < n) {
                if (pos[j + 1] > pos[j]) {
                    rising = true;
                } else if (rising) {
                    break;
                }
                j++;
            }
            i = j + 1;
        }
        return ans;
    }
}
```

Code files in this folder: [GFG-Minimum-Deques-to-Sort-Array.java](GFG-Minimum-Deques-to-Sort-Array.java), plus the animation [workflow.gif](workflow.gif).
