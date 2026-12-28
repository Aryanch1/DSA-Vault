"""
LeetCode 3964. Minimum Lights to Illuminate a Road (Medium)
URL: https://leetcode.com/problems/minimum-lights-to-illuminate-a-road/

QUESTION
A road has positions 0 to n - 1. The array lights tells us about bulbs
that already exist: if lights[i] is a positive number v, a working bulb
at position i lights every position from i - v to i + v (staying inside
the road). If lights[i] is 0 there is no working bulb at position i.
We may add new bulbs anywhere; an added bulb lights its own position
and the one position on each side of it. What is the smallest number
of added bulbs that makes every position on the road lit?

HOW I SOLVED IT
1. First mark which positions the existing bulbs already light. Doing
   this one position at a time could be slow, so I use a difference
   array: a helper array where I add 1 where a lit stretch starts and
   subtract 1 just after where it ends. A running total over this
   helper then tells me, at each position, how many existing bulbs
   light it. A running total above 0 means the position is already lit.
2. Walk along the road from left to right. Lit positions need nothing,
   so skip them.
3. When I reach the first dark position, an added bulb must light it.
   The best place is one step to its right, because that bulb then
   lights the dark position and the next two positions as well, which
   is the most new ground one added bulb can cover. Placing it further
   left would waste coverage on positions already passed. This
   "always fix the leftmost problem in the best possible way" choice
   is called a greedy choice, and it is safe here.
4. Count that bulb, jump past the three positions it lights, and keep
   walking. Repeat step 3 for every new dark position.
5. Sample check: lights = [0, 0, 0, 0] needs 2 added bulbs, and
   lights = [0, 0, 0, 2, 0] needs 1. Submitted.

Pattern: Arrays (Difference Array and Greedy)
Time Complexity: O(n)
Space Complexity: O(n)
"""

class Solution:
    def minLights(self, lights):
        n = len(lights)
        diff = [0] * (n + 1)
        for i, v in enumerate(lights):
            if v > 0:
                l = max(0, i - v)
                r = min(n - 1, i + v)
                diff[l] += 1
                diff[r + 1] -= 1
        ans = 0
        cover = 0
        i = 0
        while i < n:
            cover += diff[i]
            if cover > 0:
                i += 1
                continue
            ans += 1
            for k in range(3):
                if i >= n:
                    break
                if k > 0:
                    cover += diff[i]
                i += 1
        return ans
