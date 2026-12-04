"""
LeetCode 3884. First Matching Character From Both Ends (Easy)
https://leetcode.com/problems/first-matching-character-from-both-ends/

Return the smallest index i such that s[i] == s[n - 1 - i], or -1 if none.
Pattern: two pointers walking in from both ends.
Time: O(n)  Space: O(1)
"""


class Solution:
    def firstMatchingIndex(self, s: str) -> int:
        n = len(s)
        for i in range(n):
            if s[i] == s[n - 1 - i]:
                return i
        return -1
