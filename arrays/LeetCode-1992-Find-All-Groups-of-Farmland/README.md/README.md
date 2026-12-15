# [LeetCode 1992 - Find All Groups of Farmland](https://leetcode.com/problems/find-all-groups-of-farmland/)

- **Difficulty:** Medium
- **Problem Type:** Arrays
- **Pattern:** Arrays / Matrix scan
- **Time Complexity:** O(m * n)
- **Space Complexity:** O(1) extra besides output

## The question, in plain words

You are given a binary matrix where `1` means farmland and `0` means forest. Every group of farmland forms a rectangle, and no two groups touch each other, not even at the corners. For each group, report its top-left corner and its bottom-right corner as `[r1, c1, r2, c2]`.

## Watch the workflow

> 🎬 Workflow GIF: missing (not present in this folder yet).

## Instructions, step by step

1. Walk through every cell of the matrix, row by row.
2. A cell starts a new farmland group only if it is `1` and the cell above it is `0` (or there is no row above) and the cell to its left is `0` (or there is no column to the left). That makes it the top-left corner.
3. From that corner, walk down while the cells below are `1` to find the bottom row.
4. Walk right while the cells to the right are `1` to find the rightmost column.
5. Save `[top, left, bottom, right]` for this group.
6. Keep scanning; cells inside a group never pass the top-left test, so each group is counted exactly once.

## Flowchart

```mermaid
flowchart TD
    A[Scan every cell row by row] --> B{Cell is 1 and cell above is 0 or none and cell left is 0 or none?}
    B -- No --> A
    B -- Yes --> C[This is a top-left corner]
    C --> D[Walk down while cells are 1 to find bottom row]
    D --> E[Walk right while cells are 1 to find right column]
    E --> F[Save top left bottom right]
    F --> A
```

## The answer

Worked sample: `land = [[1,0,0],[0,1,1],[0,1,1]]`. The single `1` at `(0,0)` has nothing above or left, so it is a corner; walking down and right stops immediately, giving `[0,0,0,0]`. The `1` at `(1,1)` also has `0` above and left, so it starts the second group; walking down reaches row 2 and walking right reaches column 2, giving `[1,1,2,2]`. Answer: `[[0,0,0,0],[1,1,2,2]]`.

Code files in this folder: [Java](LeetCode-1992-Find-All-Groups-of-Farmland.java) · [Python](leetcode_1992_find_all_groups_of_farmland.py)

```java
class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length, n = land[0].length;
        java.util.List<int[]> res = new java.util.ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1 && (i == 0 || land[i-1][j] == 0) && (j == 0 || land[i][j-1] == 0)) {
                    int r = i, c = j;
                    while (r + 1 < m && land[r+1][j] == 1) r++;
                    while (c + 1 < n && land[i][c+1] == 1) c++;
                    res.add(new int[]{i, j, r, c});
                }
            }
        }
        return res.toArray(new int[0][]);
    }
}
```
