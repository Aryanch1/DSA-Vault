"""
LeetCode 3946. Maximum Number of Items From Sale I (Medium)
https://leetcode.com/problems/maximum-number-of-items-from-sale-i/

QUESTION
Each item has a factor and a price, and you have a budget. You may buy
at most one copy of each item. Buying an item gives a free copy of every
different item whose factor is a multiple of the bought item's factor.
Maximize the total number of items you end up with.

HOW I SOLVED IT (workflow)
1. Read the question: each item can be bought at most once, and buying
   it also brings free copies of every item whose factor is a multiple
   of its factor, so this is a 0/1 knapsack where each item's value is
   its unlock count.
2. For each item, count cnt: the number of items whose factor is
   divisible by this item's factor (itself plus its free copies).
3. Update the knapsack table backwards from budget down to the item's
   price: f[j] = max(f[j], f[j - price] + cnt), so each item is used
   at most once.
4. After all items, take the best over every spend i: f[i] plus the
   cheapest items the leftover budget can still buy, (budget - i) / mn.
5. Return that best total.
6. Checked against the samples, then submitted.

Pattern: Dynamic programming (0/1 knapsack)
Time: O(n^2 + n * budget)  Space: O(budget)
"""


class Solution:
    def maximumSaleItems(self, items: list[list[int]], budget: int) -> int:
        f = [0] * (budget + 1)
        mn = 2_147_483_647
        for item in items:
            factor, price = item[0], item[1]
            mn = min(mn, price)
            cnt = 0
            for other in items:
                if other[0] % factor == 0:
                    cnt += 1
            for j in range(budget, price - 1, -1):
                f[j] = max(f[j], f[j - price] + cnt)
        ans = 0
        for i in range(budget + 1):
            ans = max(ans, f[i] + (budget - i) // mn)
        return ans
