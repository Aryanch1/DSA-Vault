"""
LeetCode 1202. Smallest String With Swaps (Medium)
https://leetcode.com/problems/smallest-string-with-swaps/

QUESTION
You are given a string s and pairs of indices that can be swapped any
number of times. Return the lexicographically smallest string you can
get by swapping characters at those indices.

HOW I SOLVED IT (workflow)
1. Read the question and notice swaps connect indices, so indices linked
   by pairs (directly or through other indices) can freely exchange
   characters: this is a Union-Find shape.
2. Union every pair, then group indices by their root; each group holds
   the positions whose characters can be permuted among themselves.
3. For each group, collect its characters, sort them, sort the indices,
   and place the smallest characters at the smallest indices.
4. Build the answer string from the placed characters and return it.
5. Checked against the samples, then submitted.

Pattern: Union-Find (Disjoint Set Union)
Time: O(n log n)  Space: O(n)
"""


class Solution:
    def smallestStringWithSwaps(self, s: str, pairs: list[list[int]]) -> str:
        n = len(s)
        parent = list(range(n))

        def find(x: int) -> int:
            if parent[x] != x:
                parent[x] = find(parent[x])
            return parent[x]

        def union(a: int, b: int) -> None:
            ra, rb = find(a), find(b)
            if ra != rb:
                parent[ra] = rb

        for p in pairs:
            union(p[0], p[1])
        groups: dict[int, list[int]] = {}
        for i in range(n):
            groups.setdefault(find(i), []).append(i)
        ans = list(s)
        for idx in groups.values():
            chars = sorted(s[i] for i in idx)
            idx.sort()
            for i, ch in zip(idx, chars):
                ans[i] = ch
        return "".join(ans)
