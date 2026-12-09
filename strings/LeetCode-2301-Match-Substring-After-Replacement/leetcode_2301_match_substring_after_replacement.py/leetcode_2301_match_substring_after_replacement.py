# LeetCode 2301. Match Substring After Replacement (Hard)
# https://leetcode.com/problems/match-substring-after-replacement/
#
# QUESTION
# Given strings s and sub and a list of character mappings, return
# true if sub can be changed into a substring of s by replacing some
# of its characters, where each replacement changes a character into
# a character it is allowed to become. A character may also stay
# unchanged.
#
# HOW I SOLVED IT (workflow)
# 1. Read the question and notice that only the letters of sub can
#    change, and only into letters the mappings allow, so a lookup
#    set for allowed replacements is the right shape.
# 2. Build a set of (old, new) pairs from the mappings.
# 3. Try every starting position i in s where sub could fit.
# 4. At each start, compare letter by letter: the letter in s must
#    either equal the letter in sub, or be a letter that letter may
#    be replaced with. The first position that matches all the way
#    through is the answer, True.
# 5. If no starting position works, return False.
# 6. Checked against the samples by hand; submission is pending because
#    LeetCode sign-in was blocked by a Cloudflare human-verification
#    check on 2026-12-09, so this code has not been accepted yet.
#
# Pattern: string matching with a replacement map.
# Time: O(n * m)  Space: O(1)
from typing import List


class Solution:
    def matchReplacement(self, s: str, sub: str, mappings: List[List[str]]) -> bool:
        can = set()
        for old, new in mappings:
            can.add((old, new))
        n, m = len(s), len(sub)
        for i in range(n - m + 1):
            ok = True
            for j in range(m):
                a, b = s[i + j], sub[j]
                if a != b and (b, a) not in can:
                    ok = False
                    break
            if ok:
                return True
        return False
