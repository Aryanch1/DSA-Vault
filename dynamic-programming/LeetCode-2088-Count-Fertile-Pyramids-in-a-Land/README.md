# LeetCode 2088 — Count Fertile Pyramids in a Land

**Problem:** [LeetCode 2088 — Count Fertile Pyramids in a Land](https://leetcode.com/problems/count-fertile-pyramids-in-a-land/)

Difficulty: Hard

Problem Type: Dynamic Programming

**Pattern:** Prefix sums + expanding pyramid heights from each fertile cell

**Time:** O(m*n*min(m,n))  
**Space:** O(m*n) (prefix sums)

## The question, in plain words

Count all downward pyramids and upside-down pyramids made only of fertile 1 cells, each with more than 1 cell, where each next row spreads one cell wider on each side.

## Watch the workflow

The workflow GIF is pending — it will be added to this folder as `workflow.gif`.

## Instructions, step by step

1. Build row prefix sums so any row segment can be checked for all-ones in one step.
2. For each fertile cell as the top point of a downward pyramid, grow the height row by row, checking the wider segment on the new bottom row, and add 1 for each height that works.
3. Repeat the same growing upward for inverse pyramids.
4. Return the total.

## Flowchart

```mermaid
flowchart TD
    A[Build row prefix sums] --> B[Pick a fertile cell as the pyramid point]
    B --> C[Grow downward one row at a time]
    C --> D{Is the wider bottom row all ones?}
    D -- Yes --> E[Add 1 and grow taller]
    E --> C
    D -- No --> F[Grow upward for inverse pyramids]
    F --> G{Is the wider top row all ones?}
    G -- Yes --> H[Add 1 and grow taller]
    H --> F
    G -- No --> I{More fertile cells?}
    I -- Yes --> B
    I -- No --> J[Return the total]
```

## The answer

For the sample grid `[[1,1,1],[1,1,1]]` the answer is 2: one downward pyramid with its top at the middle of the top row, and one inverse pyramid with its bottom at the middle of the bottom row.

```java
class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[][] pref = new int[m][n + 1];
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++) pref[i][j + 1] = pref[i][j] + grid[i][j];
        int ans = 0;
        for (int i = 0; i < m; i++) for (int j = 0; j < n; j++) if (grid[i][j] == 1) {
            for (int h = 2; i + h - 1 < m; h++) {
                int r = i + h - 1, l = j - (h - 1), rr = j + (h - 1);
                if (l < 0 || rr >= n) break;
                if (pref[r][rr + 1] - pref[r][l] != 2 * h - 1) break;
                ans++;
            }
        }
        for (int i = 0; i < m; i++) for (int j = 0; j < n; j++) if (grid[i][j] == 1) {
            for (int h = 2; i - h + 1 >= 0; h++) {
                int r = i - h + 1, l = j - (h - 1), rr = j + (h - 1);
                if (l < 0 || rr >= n) break;
                if (pref[r][rr + 1] - pref[r][l] != 2 * h - 1) break;
                ans++;
            }
        }
        return ans;
    }
}
```

```python
class Solution:
    def countPyramids(self, grid):
        m, n = len(grid), len(grid[0])
        pref = [[0]*(n+1) for _ in range(m)]
        for i in range(m):
            for j in range(n):
                pref[i][j+1] = pref[i][j] + grid[i][j]
        ans = 0
        for i in range(m):
            for j in range(n):
                if grid[i][j] == 1:
                    h = 2
                    while i + h - 1 < m:
                        r, l, rr = i + h - 1, j - h + 1, j + h - 1
                        if l < 0 or rr >= n: break
                        if pref[r][rr+1] - pref[r][l] != 2*h - 1: break
                        ans += 1; h += 1
                    h = 2
                    while i - h + 1 >= 0:
                        r, l, rr = i - h + 1, j - h + 1, j + h - 1
                        if l < 0 or rr >= n: break
                        if pref[r][rr+1] - pref[r][l] != 2*h - 1: break
                        ans += 1; h += 1
        return ans
```

Code files: [Java](LeetCode-2088-Count-Fertile-Pyramids-in-a-Land.java) · [Python](leetcode_2088_count_fertile_pyramids_in_a_land.py)
