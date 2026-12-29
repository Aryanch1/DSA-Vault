/*
 * LeetCode 3530. Maximum Profit from Valid Topological Order in DAG (Hard)
 * https://leetcode.com/problems/maximum-profit-from-valid-topological-order-in-dag/
 *
 * QUESTION
 * There are n tasks (nodes) numbered 0 to n - 1. Some tasks must finish
 * before others: an edge u -> v means u must come before v. This kind of
 * network with no cycles is called a DAG. Each node i has a score. We line
 * the nodes up in an order that respects every edge (a topological order).
 * The node placed at position p (counting from 1) earns score times p, so
 * later positions pay more. Find the largest total profit over all valid
 * orders. n is at most 22, which is the hint that trying every subset of
 * nodes (2^n subsets) is affordable.
 *
 * HOW I SOLVED IT (workflow)
 * 1. For each node, store its prerequisites (the nodes that must come
 *    before it) as a bitmask: a number whose bits say which nodes are in
 *    a set. Bit i of prereq[v] is 1 exactly when i must come before v.
 * 2. Think of building the order one node at a time. A mask describes the
 *    set of nodes already placed. dp[mask] stores the best profit earned
 *    by placing exactly those nodes in the first positions.
 * 3. Start with the empty set: dp[0] = 0, because nothing placed earns 0.
 * 4. From a set mask, the next position is (number of nodes in mask) + 1.
 *    A node v may go next only if v is not placed yet and every
 *    prerequisite of v is already inside mask.
 * 5. Placing v next adds score[v] times the next position. Keep the
 *    maximum over all choices, because we want the most profitable order.
 * 6. The answer is dp for the full set (all nodes placed), which already
 *    holds the best profit over every valid order.
 * 7. Sample check: n = 2, edges [[0,1]], score [2,3] forces order [0,1],
 *    profit 2*1 + 3*2 = 8. n = 3, edges [[0,1],[0,2]], score [1,6,3]
 *    best order [0,2,1], profit 1*1 + 3*2 + 6*3 = 25. Both samples pass,
 *    and small random graphs were checked against brute force (trying
 *    every ordering) with matching answers.
 * 8. Submitted on LeetCode in Java (see the daily log for the verdict).
 *
 * Pattern: DP over Subsets (bitmask dynamic programming on a DAG)
 * Time: O(n * 2^n), because there are 2^n subsets and each one tries up
 * to n choices for the next node.
 * Space: O(2^n), because the dp table holds one number per subset.
 */
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];
        for (int[] e : edges) {
            prereq[e[1]] |= 1 << e[0];
        }
        int total = 1 << n;
        int[] dp = new int[total];
        java.util.Arrays.fill(dp, -1);
        dp[0] = 0;
        for (int mask = 0; mask < total; mask++) {
            if (dp[mask] < 0) continue;
            int pos = Integer.bitCount(mask) + 1;
            for (int v = 0; v < n; v++) {
                if ((mask & (1 << v)) != 0) continue;
                if ((prereq[v] & ~mask) != 0) continue;
                int next = mask | (1 << v);
                dp[next] = Math.max(dp[next], dp[mask] + score[v] * pos);
            }
        }
        return dp[total - 1];
    }
}
