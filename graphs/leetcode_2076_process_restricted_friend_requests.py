"""
LeetCode 2076. Process Restricted Friend Requests (Hard)
https://leetcode.com/problems/process-restricted-friend-requests/

QUESTION
There are n people and a list of restricted pairs who must never end up
friends. Process friend requests in order: accept a request unless it
would connect a restricted pair, and return true or false for each
request.

HOW I SOLVED IT (workflow)
1. Read the question and notice friendships merge groups, and a merge is
   forbidden if it would put a restricted pair in the same group: this
   is Union-Find with a check before each union.
2. Start with every person in their own set; for each request, find the
   roots of the two people.
3. If the roots are already the same, the request succeeds with nothing
   to merge.
4. Otherwise, test every restriction: if its two people would land in
   the two roots (in either order), the request is rejected.
5. If no restriction blocks it, accept the request and union the two
   roots.
6. Checked against the samples, then submitted.

Pattern: Union-Find (Disjoint Set Union)
Time: O(q * r)  Space: O(n)
"""


class Solution:
    def friendRequests(self, n: int, restrictions: list[list[int]], requests: list[list[int]]) -> list[bool]:
        parent = list(range(n))

        def find(x: int) -> int:
            if parent[x] != x:
                parent[x] = find(parent[x])
            return parent[x]

        result = []
        for req in requests:
            u, v = req[0], req[1]
            ru, rv = find(u), find(v)
            ok = True
            if ru != rv:
                for r in restrictions:
                    rx, ry = find(r[0]), find(r[1])
                    if (rx == ru and ry == rv) or (rx == rv and ry == ru):
                        ok = False
                        break
            result.append(ok)
            if ok and ru != rv:
                parent[ru] = rv
        return result
