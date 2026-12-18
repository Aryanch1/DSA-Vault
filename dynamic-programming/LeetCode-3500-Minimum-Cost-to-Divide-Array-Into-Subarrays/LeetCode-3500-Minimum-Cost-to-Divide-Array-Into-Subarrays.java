// LeetCode 3500. Minimum Cost to Divide Array Into Subarrays
// https://leetcode.com/problems/minimum-cost-to-divide-array-into-subarrays/
//
// QUESTION:
// You have two lists of the same length, nums and cost, and a number k. Cut nums into groups
// that keep the original order. The price of a group is: (the sum of every nums value from the
// very start up to the end of this group, plus k times the group number, where the first group
// is number 1) multiplied by (the sum of the cost values inside this group). Choose the cuts
// so the total price of all groups is as small as possible, and return that smallest total.
//
// HOW I SOLVED IT:
// 1. Goal in plain words: choose where to cut the list into groups so the total price is the
//    smallest possible.
// 2. A prefix sum is a running total. Build running totals of nums and of cost, because then
//    the sum of any group is one subtraction instead of adding the whole group again.
// 3. The tricky part is k times the group number. Rewrite it: group number equals 1 plus the
//    number of cuts before the group. So every group pays k once, and each cut adds k
//    multiplied by all the cost values after that cut, because every later group counts that
//    cut.
// 4. After that rewrite, the price of one group depends only on where it starts and ends,
//    never on how many groups came before. That is what makes the problem solvable piece by
//    piece.
// 5. Dynamic programming means solving small pieces first and reusing their answers. Here
//    dp[i] means the cheapest total price for the first i items. dp[0] is 0, because no items
//    cost nothing.
// 6. For each end position i, try every possible start j of the last group. The candidate
//    price is dp[j] (cheapest price before this group) plus this group's own price, plus the
//    cut charge if j is not the very start. Keep the smallest candidate as dp[i].
// 7. Trying every start for every end is n times n tries, which is fine for n up to 1000. Use
//    long numbers because the price can grow past what an int can hold.
// 8. Sample check: nums [3,1,4], cost [4,6,6], k 1. Best cut is [3,1] then [4]. First group:
//    (3+1+1) x (4+6) = 50. Second group: (3+1+4+2) x 6 = 60. Total 110, which matches the
//    sample. Submitted on LeetCode in Java.
//
// Pattern: Dynamic Programming: dp over cut positions with prefix sums and a cut charge rewrite
// Complexity: Time O(n^2), Space O(n)
//
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNum = new long[n + 1];
        long[] prefCost = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefNum[i + 1] = prefNum[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }
        long[] dp = new long[n + 1];
        java.util.Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                long boundary = (j == 0) ? 0 : (long) k * (prefCost[n] - prefCost[j]);
                long cand = dp[j] + (prefNum[i] + k) * (prefCost[i] - prefCost[j]) + boundary;
                dp[i] = Math.min(dp[i], cand);
            }
        }
        return dp[n];
    }
}
