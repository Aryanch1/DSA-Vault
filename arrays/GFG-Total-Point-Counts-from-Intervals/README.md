# GeeksforGeeks Total Point Counts from Intervals

Problem link: https://www.geeksforgeeks.org/problems/total-point-counts-from-intervals/1

Difficulty: Easy
Problem Type: Arrays
Pattern: Difference array with a prefix sum walk, range add in O(1) per interval
Time Complexity: O(n + number of intervals), one pass over each
Space Complexity: O(n) for the difference array and the returned array

## The question, in plain words

There are n points numbered from 0 to n - 1. Think of them as n boxes in a row, each starting with the number 0 inside.

You are given a list of intervals. Each interval is written [l, r, count] and means: add count to every point from l to r, including both ends. After every interval has been applied, return an array holding the final total at each point, in order.

For example, with n = 5 and intervals [[0,1,9],[1,3,5],[2,4,7]]: the first interval makes the points [9, 9, 0, 0, 0], the second makes them [9, 14, 5, 5, 0], and the third makes them [9, 14, 12, 12, 7], which is the answer.

## Watch the workflow

![Animated workflow](workflow.gif)

## Instructions, step by step

1. Goal in plain words: find the final total at every point after all interval additions, fast, even when there are up to 100000 points and 100000 intervals.
2. Updating every point inside every interval could mean billions of steps, so instead record only where the total changes. This record is called a difference array: an array of change markers, one per point, all starting at 0.
3. For each interval [l, r, count], write +count at position l, meaning the total rises by count starting at l, and write -count at position r + 1, meaning that rise ends just after r. Two small writes replace updating the whole range.
4. Walk the points once from left to right, keeping a running total. At each point, first add its change marker to the running total. The running total is now exactly that point's final total, because every interval covering this point has already started and has not ended yet, and every interval not covering it either has not started or has already been cancelled by its -count marker.
5. Store the running total as the answer for that point and move on. After the last point, return the answer array.
6. Sample check: n = 5, intervals [[0,1,9],[1,3,5],[2,4,7]]. Markers are +9 at 0, -9 at 2, +5 at 1, -5 at 4, +7 at 2. Walking left to right gives totals 9, 14, 12, 12, 7, matching the sample output [9, 14, 12, 12, 7].

## Flowchart

```mermaid
flowchart TD
    A[Goal: final total at every point after all interval additions] --> B[Create a difference array of change markers, all zero]
    B --> C{Is there another interval?}
    C -->|Yes| D[Add count at position l and subtract count at position r plus 1]
    D --> C
    C -->|No| E[Walk points left to right keeping a running total]
    E --> F[Add this point change marker to the running total]
    F --> G[Running total is this point final total, store it]
    G --> H{Is there another point?}
    H -->|Yes| E
    H -->|No| I[Return the answer array]
```

## The answer

For the sample n = 5, intervals [[0,1,9],[1,3,5],[2,4,7]]: the change markers are +9 at point 0, +5 at point 1, then -9 and +7 both at point 2 which combine to -2, and -5 at point 4. Walking left to right, the running total becomes 9 at point 0, 14 at point 1, 12 at point 2, stays 12 at point 3, and drops to 7 at point 4. So the final totals are [9, 14, 12, 12, 7], matching the sample.

```java
class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        int[] diff = new int[n + 1];
        for (int[] interval : intervals) {
            int l = interval[0];
            int r = interval[1];
            int count = interval[2];
            diff[l] += count;
            if (r + 1 < n) {
                diff[r + 1] -= count;
            }
        }
        int[] ans = new int[n];
        int running = 0;
        for (int i = 0; i < n; i++) {
            running += diff[i];
            ans[i] = running;
        }
        return ans;
    }
}
```

Code files in this folder:
- [Java solution](GFG-Total-Point-Counts-from-Intervals.java)
