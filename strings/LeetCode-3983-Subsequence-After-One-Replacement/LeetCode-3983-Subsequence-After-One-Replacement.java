/*
 * Problem: 3983. Subsequence After One Replacement
 * URL: https://leetcode.com/problems/subsequence-after-one-replacement/
 *
 * QUESTION
 * Given two strings s and t, you may replace at most one character in s with
 * any letter. Return true if the changed s can appear inside t in order
 * (as a subsequence, meaning its characters appear in t in the same order,
 * not necessarily side by side), and false otherwise.
 *
 * HOW I SOLVED IT
 * 1. If s is longer than t, it can never fit inside t, so return false.
 * 2. Match s from the left as early as possible in t and remember, for every
 *    prefix (starting part) of s, where in t that match ends. This is pref.
 * 3. If the whole of s matches this way, return true with no replacement.
 * 4. Match s from the right as late as possible in t and remember, for every
 *    suffix (ending part) of s, where in t that match starts. This is suff.
 * 5. Try every position k in s as the one replaced character: the part before
 *    k must match before some free character in t, and the part after k must
 *    match after it. If such a free character exists, return true.
 * 6. If no position works, return false.
 * 7. Sample check: s = "cat", t = "chat" matches in order, so true.
 *    Submitted and Accepted.
 *
 * Pattern: Strings (Two Pointers)
 * Time Complexity: O(|s| + |t|)
 * Space Complexity: O(|s|)
 */

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        if (n > m) return false;
        int[] pref = new int[n + 1];
        pref[0] = 0;
        int p = 0;
        boolean ok = true;
        for (int i = 0; i < n; i++) {
            if (!ok) { pref[i + 1] = -1; continue; }
            while (p < m && t.charAt(p) != s.charAt(i)) p++;
            if (p == m) { ok = false; pref[i + 1] = -1; }
            else { p++; pref[i + 1] = p; }
        }
        if (ok) return true;
        int[] suff = new int[n + 1];
        suff[n] = m;
        int q = m - 1;
        boolean okR = true;
        for (int i = n - 1; i >= 0; i--) {
            if (!okR) { suff[i] = -1; continue; }
            while (q >= 0 && t.charAt(q) != s.charAt(i)) q--;
            if (q < 0) { okR = false; suff[i] = -1; }
            else { suff[i] = q; q--; }
        }
        for (int k = 0; k < n; k++) {
            int left = pref[k];
            int right = suff[k + 1];
            if (left == -1 || right == -1) continue;
            if (left < right) return true;
        }
        return false;
    }
}
