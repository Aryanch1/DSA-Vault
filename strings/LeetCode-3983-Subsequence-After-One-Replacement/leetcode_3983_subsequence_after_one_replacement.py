# Problem: 3983. Subsequence After One Replacement
# URL: https://leetcode.com/problems/subsequence-after-one-replacement/
#
# QUESTION
# Given two strings s and t, you may replace at most one character in s with
# any letter. Return true if the changed s can appear inside t in order
# (as a subsequence), and false otherwise.
#
# HOW I SOLVED IT
# 1. If s is longer than t, return False.
# 2. Match s from the left as early as possible in t (pref positions).
# 3. If the whole of s matches, return True.
# 4. Match s from the right as late as possible in t (suff positions).
# 5. For each position k to replace, check a free t character exists between
#    the prefix match end and the suffix match start; if yes, return True.
# 6. Otherwise return False.
# 7. Sample check: s = "cat", t = "chat" gives True. Submitted and Accepted.
#
# Pattern: Strings (Two Pointers)
# Time Complexity: O(|s| + |t|)
# Space Complexity: O(|s|)

class Solution:
    def canMakeSubsequence(self, s: str, t: str) -> bool:
        n, m = len(s), len(t)
        if n > m:
            return False
        pref = [0] * (n + 1)
        p = 0
        ok = True
        for i in range(n):
            if not ok:
                pref[i + 1] = -1
                continue
            while p < m and t[p] != s[i]:
                p += 1
            if p == m:
                ok = False
                pref[i + 1] = -1
            else:
                p += 1
                pref[i + 1] = p
        if ok:
            return True
        suff = [0] * (n + 1)
        suff[n] = m
        q = m - 1
        ok_r = True
        for i in range(n - 1, -1, -1):
            if not ok_r:
                suff[i] = -1
                continue
            while q >= 0 and t[q] != s[i]:
                q -= 1
            if q < 0:
                ok_r = False
                suff[i] = -1
            else:
                suff[i] = q
                q -= 1
        for k in range(n):
            left, right = pref[k], suff[k + 1]
            if left == -1 or right == -1:
                continue
            if left < right:
                return True
        return False
