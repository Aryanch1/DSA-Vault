"""
LeetCode 2060. Check if an Original String Exists Given Two Encoded Strings
Problem link: https://leetcode.com/problems/check-if-an-original-string-exists-given-two-encoded-strings/

QUESTION
An original string of lowercase letters can be encoded by splitting it into
pieces and replacing some pieces with their lengths written as numbers.
Given two encoded strings s1 and s2, return true if one single original
string could have produced both encodings, and false otherwise. A number
in an encoded string stands for that many unknown letters, and a run of
digits can be split into several numbers in different ways, for example
"123" can mean 1 then 2 then 3, or 12 then 3, or 1 then 23, or 123.

HOW I SOLVED IT
1. Walk through both encoded strings together, keeping three things: how
   far we are in s1, how far we are in s2, and a balance called diff.
   A positive diff means s1 has promised that many extra unknown letters
   that s2 still has to account for; a negative diff means the opposite.
2. If diff is positive, s2 must pay the debt first: a letter in s2 pays
   one letter of the debt, and a number in s2 promises unknown letters
   of its own, which reduces the debt by that number. Try every way of
   splitting the digit run.
3. If diff is negative, do the mirror image with s1 paying the debt.
4. If diff is zero, both sides are even. Two letters must be identical
   to continue. A number on either side creates a new debt for the other
   side, again trying every split of the digit run.
5. Remember every state already tried (this is memoisation, meaning we
   store answers to small sub-problems so we never solve them twice),
   because many different paths reach the same state.
6. The answer is true only if both strings end at the same time with a
   zero balance, meaning every promised letter was matched.
7. Sample check: s1 = "l123e" and s2 = "44". Splitting 123 as 1, 2, 3
   makes s1 promise 1 + 1 + 2 + 3 + 1 = 8 letters with 'l' first and 'e'
   last, and s2 promises 4 + 4 = 8 letters, so "leetcode" fits both and
   the answer is true, matching the sample. Submitted on LeetCode.

Pattern: Dynamic programming with memoisation on two positions plus a length balance
Time Complexity: O(m * n * D) states, where m and n are the string lengths and D is the possible balance range (about 2000); each state tries at most 3 digit splits
Space Complexity: O(m * n * D) for the memo table
"""


from functools import lru_cache


class Solution:
    def possiblyEquals(self, s1: str, s2: str) -> bool:
        @lru_cache(maxsize=None)
        def dfs(i: int, j: int, diff: int) -> bool:
            if i == len(s1) and j == len(s2):
                return diff == 0
            if diff > 0:
                if j >= len(s2):
                    return False
                if s2[j].isalpha():
                    return dfs(i, j + 1, diff - 1)
                v = 0
                k = j
                while k < len(s2) and s2[k].isdigit():
                    v = v * 10 + int(s2[k])
                    if dfs(i, k + 1, diff - v):
                        return True
                    k += 1
                return False
            if diff < 0:
                if i >= len(s1):
                    return False
                if s1[i].isalpha():
                    return dfs(i + 1, j, diff + 1)
                v = 0
                k = i
                while k < len(s1) and s1[k].isdigit():
                    v = v * 10 + int(s1[k])
                    if dfs(k + 1, j, diff + v):
                        return True
                    k += 1
                return False
            if i >= len(s1) or j >= len(s2):
                return False
            a, b = s1[i], s2[j]
            if a.isalpha() and b.isalpha():
                return a == b and dfs(i + 1, j + 1, 0)
            if a.isdigit():
                v = 0
                k = i
                while k < len(s1) and s1[k].isdigit():
                    v = v * 10 + int(s1[k])
                    if dfs(k + 1, j, v):
                        return True
                    k += 1
                return False
            v = 0
            k = j
            while k < len(s2) and s2[k].isdigit():
                v = v * 10 + int(s2[k])
                if dfs(i, k + 1, -v):
                    return True
                k += 1
            return False

        return dfs(0, 0, 0)
