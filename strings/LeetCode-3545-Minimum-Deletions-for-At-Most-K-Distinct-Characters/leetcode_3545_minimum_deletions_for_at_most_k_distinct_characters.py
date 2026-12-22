"""
LeetCode 3545. Minimum Deletions for At Most K Distinct Characters
Problem link: https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/description/?envType=daily-question&envId=2026-12-22

QUESTION
You are given a string s of lowercase English letters and an integer k.
Delete some characters (possibly none) so that the number of distinct
characters left in the string is at most k. Distinct means different:
the string "yyy" has 1 distinct character, the letter y. Return the
minimum number of deletions needed.

HOW I SOLVED IT
1. Goal in plain words: keep at most k different letters, and delete as
   few characters as possible while doing it.
2. Count how many times each letter appears. Deleting a letter from the
   final string means deleting every copy of it, so the cost of removing
   one distinct letter is exactly its count.
3. To delete the fewest characters, remove the rarest letters first,
   because each one costs the fewest deletions. So sort the counts of
   the letters that appear, smallest first.
4. If there are more distinct letters than k, the extra letters are the
   ones that must go completely: distinct letters minus k of them.
   Add up the smallest counts, that many of them. That sum is the answer.
   If distinct letters are already at most k, nothing is removed and the
   answer is 0.
5. Sample check: s = "yyyzz", k = 1. y appears 3 times, z appears 2
   times, so 2 distinct letters and 1 must go. The smallest count is 2,
   so the answer is 2, matching the sample. Submitted on LeetCode and
   Accepted (936/936 test cases).

Pattern: Frequency counting, then greedy removal of the rarest letters
Time Complexity: O(n + 26 log 26), one pass over the string plus sorting at most 26 counts
Space Complexity: O(1), at most 26 distinct letters
"""


class Solution:
    def minDeletion(self, s: str, k: int) -> int:
        freq = [0] * 26
        for c in s:
            freq[ord(c) - ord("a")] += 1
        counts = sorted(f for f in freq if f > 0)
        distinct_to_remove = len(counts) - k
        deletions = 0
        for i in range(distinct_to_remove):
            deletions += counts[i]
        return deletions
