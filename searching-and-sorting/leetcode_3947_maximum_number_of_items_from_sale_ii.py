"""
LeetCode 3947. Maximum Number of Items From Sale II (Medium)
https://leetcode.com/problems/maximum-number-of-items-from-sale-ii/

QUESTION
Each item has a factor and a price, and you have a budget. You may buy
any number of copies of each item. Buying a copy gives a free copy of a
different item whose factor is a multiple of the bought item's factor.
Maximize the total number of items you end up with.

HOW I SOLVED IT (workflow)
1. Read the question and the hint: each bought copy can earn at most
   one free copy per other item it unlocks, so a copy is worth two
   items when it unlocks something.
2. Count how many items have each factor, then for every factor f add
   up the counts of its multiples to get divCount[f], the number of
   items a bought item of factor f unlocks (itself included).
3. For each item, its gain is divCount[factor] - 1; only items with a
   positive gain and a price cheaper than twice the cheapest price
   are worth buying for the bonus.
4. Sort those items by price and greedily buy as many as the remaining
   budget allows, capped by each item's gain; each such copy counts
   double.
5. Spend the leftover budget on the cheapest item overall and return
   the total.
6. Checked against the samples, then submitted.

Pattern: Greedy with sorting
Time: O(n log n)  Space: O(n)
"""


class Solution:
    def maximumSaleItems(self, items: list[list[int]], budget: int) -> int:
        n = len(items)
        cnt = [0] * (n + 1)
        min_price = 2_147_483_647
        for it in items:
            cnt[it[0]] += 1
            min_price = min(min_price, it[1])
        div_count = [0] * (n + 1)
        for f in range(1, n + 1):
            for m in range(f, n + 1, f):
                div_count[f] += cnt[m]
        pairs = []
        for it in items:
            gain = div_count[it[0]] - 1
            if gain > 0 and it[1] < 2 * min_price:
                pairs.append((it[1], gain))
        pairs.sort(key=lambda a: a[0])
        spent = 0
        doubles = 0
        for p in pairs:
            can_afford = (budget - spent) // p[0]
            if can_afford <= 0:
                break
            take = min(p[1], can_afford)
            doubles += take
            spent += take * p[0]
        ans = 2 * doubles + (budget - spent) // min_price
        return ans
