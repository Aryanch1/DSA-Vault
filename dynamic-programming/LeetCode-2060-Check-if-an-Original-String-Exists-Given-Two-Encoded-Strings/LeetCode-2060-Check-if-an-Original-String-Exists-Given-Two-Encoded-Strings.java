/*
 * LeetCode 2060. Check if an Original String Exists Given Two Encoded Strings
 * Problem link: https://leetcode.com/problems/check-if-an-original-string-exists-given-two-encoded-strings/
 *
 * QUESTION
 * An original string of lowercase letters can be encoded by splitting it into
 * pieces and replacing some pieces with their lengths written as numbers.
 * Given two encoded strings s1 and s2, return true if one single original
 * string could have produced both encodings, and false otherwise. A number
 * in an encoded string stands for that many unknown letters, and a run of
 * digits can be split into several numbers in different ways, for example
 * "123" can mean 1 then 2 then 3, or 12 then 3, or 1 then 23, or 123.
 *
 * HOW I SOLVED IT
 * 1. Walk through both encoded strings together, keeping three things: how
 *    far we are in s1, how far we are in s2, and a balance called diff.
 *    A positive diff means s1 has promised that many extra unknown letters
 *    that s2 still has to account for; a negative diff means the opposite.
 * 2. If diff is positive, s2 must pay the debt first: a letter in s2 pays
 *    one letter of the debt, and a number in s2 promises unknown letters
 *    of its own, which reduces the debt by that number. Try every way of
 *    splitting the digit run.
 * 3. If diff is negative, do the mirror image with s1 paying the debt.
 * 4. If diff is zero, both sides are even. Two letters must be identical
 *    to continue. A number on either side creates a new debt for the other
 *    side, again trying every split of the digit run.
 * 5. Remember every state already tried (this is memoisation, meaning we
 *    store answers to small sub-problems so we never solve them twice),
 *    because many different paths reach the same state.
 * 6. The answer is true only if both strings end at the same time with a
 *    zero balance, meaning every promised letter was matched.
 * 7. Sample check: s1 = "l123e" and s2 = "44". Splitting 123 as 1, 2, 3
 *    makes s1 promise 1 + 1 + 2 + 3 + 1 = 8 letters with 'l' first and 'e'
 *    last, and s2 promises 4 + 4 = 8 letters, so "leetcode" fits both and
 *    the answer is true, matching the sample. Submitted on LeetCode.
 *
 * Pattern: Dynamic programming with memoisation on two positions plus a length balance
 * Time Complexity: O(m * n * D) states, where m and n are the string lengths and D is the possible balance range (about 2000); each state tries at most 3 digit splits
 * Space Complexity: O(m * n * D) for the memo table
 */

class Solution {
    private String s1, s2;
    private Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        memo = new Boolean[s1.length() + 1][s2.length() + 1][2001];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == s1.length() && j == s2.length()) return diff == 0;
        if (memo[i][j][diff + 1000] != null) return memo[i][j][diff + 1000];
        boolean ans = false;
        if (diff > 0) {
            if (j < s2.length()) {
                char c = s2.charAt(j);
                if (Character.isLetter(c)) {
                    ans = dfs(i, j + 1, diff - 1);
                } else {
                    int v = 0;
                    for (int k = j; k < s2.length() && Character.isDigit(s2.charAt(k)); k++) {
                        v = v * 10 + (s2.charAt(k) - '0');
                        if (dfs(i, k + 1, diff - v)) { ans = true; break; }
                    }
                }
            }
        } else if (diff < 0) {
            if (i < s1.length()) {
                char c = s1.charAt(i);
                if (Character.isLetter(c)) {
                    ans = dfs(i + 1, j, diff + 1);
                } else {
                    int v = 0;
                    for (int k = i; k < s1.length() && Character.isDigit(s1.charAt(k)); k++) {
                        v = v * 10 + (s1.charAt(k) - '0');
                        if (dfs(k + 1, j, diff + v)) { ans = true; break; }
                    }
                }
            }
        } else {
            if (i < s1.length() && j < s2.length()) {
                char a = s1.charAt(i), b = s2.charAt(j);
                if (Character.isLetter(a) && Character.isLetter(b)) {
                    ans = a == b && dfs(i + 1, j + 1, 0);
                } else if (Character.isDigit(a)) {
                    int v = 0;
                    for (int k = i; k < s1.length() && Character.isDigit(s1.charAt(k)); k++) {
                        v = v * 10 + (s1.charAt(k) - '0');
                        if (dfs(k + 1, j, v)) { ans = true; break; }
                    }
                } else {
                    int v = 0;
                    for (int k = j; k < s2.length() && Character.isDigit(s2.charAt(k)); k++) {
                        v = v * 10 + (s2.charAt(k) - '0');
                        if (dfs(i, k + 1, -v)) { ans = true; break; }
                    }
                }
            }
        }
        memo[i][j][diff + 1000] = ans;
        return ans;
    }
}
