/*
 * LeetCode 2088 — Count Fertile Pyramids in a Land
 * https://leetcode.com/problems/count-fertile-pyramids-in-a-land/
 *
 * QUESTION
 * --------
 * A pyramid in a land is a set of cells with the following criteria:
 * - The number of cells in the pyramid is greater than 1 and all cells are fertile.
 * - The apex of the pyramid is the topmost cell of the pyramid. The height of a pyramid is the number of rows it covers. Let (r, c) be the apex of the pyramid, and its height be h. Then, the pyramid consists of cells (i, j) where r <= i <= r + h - 1 and c - (i - r) <= j <= c + (i - r).
 * - An inverse pyramid is similar, except it is upside down: the apex is the bottommost cell and each row above spreads one cell wider on each side.
 * Return the total number of pyramids that can be found in grid.
 *
 * HOW I SOLVED IT
 * ---------------
 * 1. Build row prefix sums so any row segment can be checked for all-ones in one step.
 * 2. For each fertile cell as the top point of a downward pyramid, grow the height row by row, checking the wider segment on the new bottom row, and add 1 for each height that works.
 * 3. Repeat the same growing upward for inverse pyramids.
 * 4. Return the total.
 * 5. Sample check: [[1,1,1],[1,1,1]] -> 2, as expected.
 * 6. Submitted on LeetCode — Accepted.
 *
 * Pattern: Dynamic Programming — prefix sums + expanding pyramid heights
 * Time: O(m*n*min(m,n))
 * Space: O(m*n)
 */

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
