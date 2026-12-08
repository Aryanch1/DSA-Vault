/*
 * LeetCode 2256. Minimum Average Difference (Medium)
 * https://leetcode.com/problems/minimum-average-difference/
 *
 * QUESTION
 * Given an array, for each position split the array into a left part
 * (from the start up to that position) and a right part (the rest).
 * Work out the average of each part, rounding down, and take the absolute
 * difference between the two averages. The average of an empty part is 0.
 * Return the smallest position whose difference is the minimum.
 *
 * HOW I SOLVED IT (workflow)
 * 1. Add up the whole array once to get the total sum.
 * 2. Walk left to right keeping a running prefix sum, which is the sum
 *    of the left part so far.
 * 3. The right sum is the total minus the prefix, so no second scan is needed.
 * 4. Divide each sum by its part length using integer division, which
 *    rounds down exactly as the problem asks.
 * 5. Keep the position with the smallest absolute difference; only replace
 *    it on a strictly smaller difference so ties keep the smallest index.
 * 6. Sample check: [2,5,3,9,5,3] gives 3, and [0] gives 0.
 *    Both samples pass, then the solution was submitted.
 *
 * Pattern: Prefix Sum, One Pass Scan
 * Time: O(n), where n is the length of the array
 * Space: O(1), only a few numbers are kept
 */
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;
        for (int x : nums) total += x;
        long prefix = 0;
        long best = Long.MAX_VALUE;
        int ans = 0;
        for (int i = 0; i < n; i++) {
            prefix += nums[i];
            long left = prefix / (i + 1);
            long right = (i == n - 1) ? 0 : (total - prefix) / (n - i - 1);
            long diff = Math.abs(left - right);
            if (diff < best) {
                best = diff;
                ans = i;
            }
        }
        return ans;
    }
}
