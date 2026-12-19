# GeeksforGeeks. Minimize the Heights

Problem link: https://www.geeksforgeeks.org/problems/minimize-the-heights3351/1

Difficulty: Medium
Problem Type: Arrays
Pattern: Sort, then try every split point between raised and lowered towers
Time Complexity: O(n log n) for sorting, then one O(n) pass
Space Complexity: O(1) extra space beyond the sorted array

## The question, in plain words

You have n towers, and arr holds the height of each tower. You are also given a positive number k. Every tower must be changed exactly once: either raise it by k or lower it by k. No tower may end up with a negative height. After changing every tower, look at the tallest tower and the shortest tower and take the difference between their heights. Return the smallest difference you can possibly achieve by choosing, for each tower, whether to raise or lower it.

## Watch the workflow

![Animated workflow](workflow.gif)

## Instructions, step by step

1. Goal in plain words: choose raise-by-k or lower-by-k for every tower, never going negative, so the tallest and shortest final heights are as close together as possible.
2. Sort the heights from smallest to largest. Why sorting helps: in a good answer, the short towers are the ones we raise and the tall towers are the ones we lowered, so after sorting there is one split point where raising stops and lowering begins.
3. Start with a safe answer: the current tallest minus the current shortest. Why this is safe: raising every tower by k, or lowering every tower by k where allowed, keeps that same difference, so the best answer can never be worse than it.
4. Try every split point i, from the second tower to the last. Towers before i are raised by k and towers from i onward are lowered by k. Trying every split covers every sensible arrangement, because of the sorting argument in step 2.
5. Skip a split if lowering tower i would make it negative, meaning arr[i] minus k is below zero. Why skip: negative heights are forbidden, and since the array is sorted, that split cannot be fixed.
6. For a split that is allowed, work out the new shortest height: it is the smaller of the smallest tower raised, arr[0] plus k, and the first lowered tower, arr[i] minus k. Those are the only two candidates for shortest, because everything else sits between them.
7. Work out the new tallest height the same way: the larger of the last raised tower, arr[i-1] plus k, and the tallest tower lowered, arr[n-1] minus k.
8. The difference for this split is tallest minus shortest. Keep the smallest difference seen over all splits.
9. Sample check: k is 2 and arr is [1, 5, 8, 10], already sorted. Split after the first tower: raise 1 to 3, lower the rest to 3, 6, 8. Shortest is 3, tallest is 8, difference 5. No split does better, so the answer is 5, matching the sample. Submitted on GeeksforGeeks in Java.

## Flowchart

```mermaid
flowchart TD
    A[Sort the tower heights] --> B[Best answer starts as tallest minus shortest]
    B --> C[Pick a split point: raise before it, lower from it on]
    C --> D{Would lowering go negative?}
    D -->|Yes| E[Skip this split]
    D -->|No| F[New shortest: smaller of first raised and first lowered]
    F --> G[New tallest: larger of last raised and last lowered]
    G --> H[Keep the smallest tallest minus shortest]
    E --> I{More split points?}
    H --> I
    I -->|Yes| C
    I -->|No| J[Return the best difference found]
```

## The answer

For the sample k = 2 with arr = [1, 5, 8, 10]: sort, giving the same order. Try the split after the first tower, so 1 is raised to 3 and 5, 8, 10 are lowered to 3, 6, 8. The final heights are [3, 3, 6, 8], shortest 3 and tallest 8, difference 5. The other splits give differences of 5 and 7, and the starting difference is 9, so the smallest is 5.

```java
class Solution {
    public int getMinDiff(int[] arr, int k) {
        java.util.Arrays.sort(arr);
        int n = arr.length;
        int ans = arr[n - 1] - arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i] - k < 0) continue;
            int lo = Math.min(arr[0] + k, arr[i] - k);
            int hi = Math.max(arr[i - 1] + k, arr[n - 1] - k);
            ans = Math.min(ans, hi - lo);
        }
        return ans;
    }
}
```

Code files in this folder:
- [Java solution](GFG-Minimize-the-Heights.java)
