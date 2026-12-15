/*
 * LeetCode 1992 - Find All Groups of Farmland
 * https://leetcode.com/problems/find-all-groups-of-farmland/
 *
 * QUESTION
 * Given a binary matrix where 1 is farmland and 0 is forest, every group
 * of farmland forms a rectangle and no two groups touch. Return the
 * top-left and bottom-right corners [r1, c1, r2, c2] of each group.
 *
 * HOW I SOLVED IT
 * 1. Scan every cell row by row.
 * 2. A cell is a top-left corner when it is 1 and the cell above and the
 *    cell to the left are 0 or do not exist.
 * 3. From the corner, walk down while cells are 1 to find the bottom row.
 * 4. Walk right while cells are 1 to find the rightmost column.
 * 5. Save [top, left, bottom, right]; inner cells never pass the corner
 *    test, so each group is counted once.
 * 6. Checked the samples with Run (all passed), then submitted: Accepted.
 *
 * Pattern: Arrays / Matrix scan
 * Time Complexity: O(m * n)
 * Space Complexity: O(1) extra besides output
 */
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
