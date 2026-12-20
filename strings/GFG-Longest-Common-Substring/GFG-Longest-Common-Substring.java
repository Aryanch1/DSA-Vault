/*
 * GeeksforGeeks Longest Common Substring
 * Problem URL: https://www.geeksforgeeks.org/problems/longest-common-substring1452/1
 *
 * QUESTION
 * Given two strings s1 and s2 made of English letters, find the length of
 * the longest substring (a piece of neighbouring characters, nothing
 * skipped) that appears in both strings. The comparison is case-sensitive,
 * so 'A' does not match 'a'. Return only the length.
 *
 * HOW I SOLVED IT
 * 1. Goal in plain words: find the length of the longest neighbouring
 *    piece of text that appears in both strings.
 * 2. Think about pieces by where they end. For every pair of positions,
 *    one in s1 and one in s2, ask how long the common piece ending
 *    exactly at those two positions is. If the two characters differ, no
 *    common piece ends there, so the length is 0.
 * 3. If the two characters are the same, the piece ending here is one
 *    character longer than the piece that ended at the previous position
 *    of both strings, which is the diagonal neighbour in the table.
 * 4. This is dynamic programming: solve small pieces first and reuse
 *    their answers. Each cell only needs the diagonal cell from the row
 *    above, so the whole table never needs to be kept.
  * 5. Keep just one row. While filling it left to right, save the diagonal
   *    value in prev before overwriting it, because the next cell needs it.
    * 6. Track the largest cell value seen; that is the answer, because every
     *    common piece ends at some pair of positions and was measured there.
     * 7. Sample check: s1 = "acbc", s2 = "abc". The piece "bc" ends at the
 *    last character of both strings with length 2, and nothing longer
 *    matches, so the answer is 2. Submitted on GeeksforGeeks in Java and
 *    accepted ("Problem Solved Successfully", 1137/1137).
 *
 * Pattern: Dynamic programming on matching endings (one rolling row)
 * Time Complexity: O(n * m) where n and m are the lengths of the strings
 * Space Complexity: O(m) for one row of the table
 */

class Solution {
    public int longCommSubstr(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        int[] dp = new int[m + 1];
        int best = 0;
        for (int i = 1; i <= n; i++) {
            int prev = 0;
            for (int j = 1; j <= m; j++) {
                int temp = dp[j];
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[j] = prev + 1;
                    best = Math.max(best, dp[j]);
                } else {
                    dp[j] = 0;
                }
                prev = temp;
            }
        }
        return best;
    }
}
