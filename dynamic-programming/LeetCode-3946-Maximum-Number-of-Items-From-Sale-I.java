/*
 * LeetCode 3946. Maximum Number of Items From Sale I (Medium)
 * https://leetcode.com/problems/maximum-number-of-items-from-sale-i/
 *
 * QUESTION
 * Each item has a factor and a price, and you have a budget. You may buy
 * at most one copy of each item. Buying an item gives a free copy of every
 * different item whose factor is a multiple of the bought item's factor.
 * Maximize the total number of items you end up with.
 *
 * HOW I SOLVED IT (workflow)
 * 1. Read the question: each item can be bought at most once, and buying
 *    it also brings free copies of every item whose factor is a multiple
 *    of its factor, so this is a 0/1 knapsack where each item's value is
 *    its unlock count.
 * 2. For each item, count cnt: the number of items whose factor is
 *    divisible by this item's factor (itself plus its free copies).
 * 3. Update the knapsack table backwards from budget down to the item's
 *    price: f[j] = max(f[j], f[j - price] + cnt), so each item is used
 *    at most once.
 * 4. After all items, take the best over every spend i: f[i] plus the
 *    cheapest items the leftover budget can still buy, (budget - i) / mn.
 * 5. Return that best total.
 * 6. Checked against the samples, then submitted.
 *
 * Pattern: Dynamic programming (0/1 knapsack)
 * Time: O(n^2 + n * budget)  Space: O(budget)
 */

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int[] f = new int[budget + 1];
        int mn = Integer.MAX_VALUE;
        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];
            mn = Math.min(mn, price);
            int cnt = 0;
            for (int[] other : items) {
                if (other[0] % factor == 0) cnt++;
            }
            for (int j = budget; j >= price; j--) {
                f[j] = Math.max(f[j], f[j - price] + cnt);
            }
        }
        int ans = 0;
        for (int i = 0; i <= budget; i++) {
            ans = Math.max(ans, f[i] + (budget - i) / mn);
        }
        return ans;
    }
}
