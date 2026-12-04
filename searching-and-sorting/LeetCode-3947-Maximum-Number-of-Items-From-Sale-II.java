/*
 * LeetCode 3947. Maximum Number of Items From Sale II (Medium)
 * https://leetcode.com/problems/maximum-number-of-items-from-sale-ii/
 *
 * QUESTION
 * Each item has a factor and a price, and you have a budget. You may buy
 * any number of copies of each item. Buying a copy gives a free copy of a
 * different item whose factor is a multiple of the bought item's factor.
 * Maximize the total number of items you end up with.
 *
 * HOW I SOLVED IT (workflow)
 * 1. Read the question and the hint: each bought copy can earn at most
 *    one free copy per other item it unlocks, so a copy is worth two
 *    items when it unlocks something.
 * 2. Count how many items have each factor, then for every factor f add
 *    up the counts of its multiples to get divCount[f], the number of
 *    items a bought item of factor f unlocks (itself included).
 * 3. For each item, its gain is divCount[factor] - 1; only items with a
 *    positive gain and a price cheaper than twice the cheapest price
 *    are worth buying for the bonus.
 * 4. Sort those items by price and greedily buy as many as the remaining
 *    budget allows, capped by each item's gain; each such copy counts
 *    double.
 * 5. Spend the leftover budget on the cheapest item overall and return
 *    the total.
 * 6. Checked against the samples, then submitted.
 *
 * Pattern: Greedy with sorting
 * Time: O(n log n)  Space: O(n)
 */

import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] cnt = new int[n + 1];
        int minPrice = Integer.MAX_VALUE;
        for (int[] it : items) {
            cnt[it[0]]++;
            minPrice = Math.min(minPrice, it[1]);
        }
        int[] divCount = new int[n + 1];
        for (int f = 1; f <= n; f++) {
            for (int m = f; m <= n; m += f) {
                divCount[f] += cnt[m];
            }
        }
        List<long[]> pairs = new ArrayList<>();
        for (int[] it : items) {
            int gain = divCount[it[0]] - 1;
            if (gain > 0 && (long) it[1] < 2L * minPrice) {
                pairs.add(new long[]{it[1], gain});
            }
        }
        pairs.sort(Comparator.comparingLong(a -> a[0]));
        long spent = 0, doubles = 0;
        for (long[] p : pairs) {
            long canAfford = (budget - spent) / p[0];
            if (canAfford <= 0) break;
            long take = Math.min(p[1], canAfford);
            doubles += take;
            spent += take * p[0];
        }
        long ans = 2 * doubles + (budget - spent) / minPrice;
        return (int) ans;
    }
}
