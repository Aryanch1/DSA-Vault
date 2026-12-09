/*
 * LeetCode 2301. Match Substring After Replacement (Hard)
 * https://leetcode.com/problems/match-substring-after-replacement/
 *
 * QUESTION
 * Given strings s and sub and a list of character mappings, return
 * true if sub can be changed into a substring of s by replacing some
 * of its characters, where each replacement changes a character into
 * a character it is allowed to become. A character may also stay
 * unchanged.
 *
 * HOW I SOLVED IT (workflow)
 * 1. Read the question and notice that only the letters of sub can
 *    change, and only into letters the mappings allow, so a lookup
 *    table for allowed replacements is the right shape.
 * 2. Build can[old][new], true when the letter old may be replaced by
 *    the letter new.
 * 3. Try every starting position i in s where sub could fit.
 * 4. At each start, compare letter by letter: the letter in s must
 *    either equal the letter in sub, or be a letter that letter may
 *    be replaced with. The first position that matches all the way
 *    through is the answer, true.
 * 5. If no starting position works, return false.
 * 6. Checked against the samples by hand; submission is pending because
 *    LeetCode sign-in was blocked by a Cloudflare human-verification
 *    check on 2026-12-09, so this code has not been accepted yet.
 *
 * Pattern: string matching with a replacement map.
 * Time: O(n * m)  Space: O(1)
 */
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] can = new boolean[128][128];
        for (char[] m : mappings) {
            can[m[0]][m[1]] = true;
        }
        int n = s.length(), m = sub.length();
        for (int i = 0; i + m <= n; i++) {
            boolean ok = true;
            for (int j = 0; j < m; j++) {
                char a = s.charAt(i + j), b = sub.charAt(j);
                if (a != b && !can[b][a]) {
                    ok = false;
                    break;
                }
            }
            if (ok) return true;
        }
        return false;
    }
}
