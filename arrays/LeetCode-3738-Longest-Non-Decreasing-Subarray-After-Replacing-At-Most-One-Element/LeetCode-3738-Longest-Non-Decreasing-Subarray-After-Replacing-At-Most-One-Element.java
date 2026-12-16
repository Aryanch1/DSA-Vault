/*
 * 3738. Longest Non-Decreasing Subarray After Replacing at Most One Element
 * https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/description/?envType=daily-question&envId=2026-12-16
 *
 * QUESTION
 * Given an array of numbers, you may replace at most one number with any
 * value. Find the length of the longest neighboring stretch that never
 * goes down (each next number is the same as or bigger than the one before).
 *
 * HOW I SOLVED IT
 * 1. Compute prefix run lengths: for each position, how long the
 *    never-going-down stretch ending there is.
 * 2. Compute suffix run lengths: for each position, how long the
 *    never-going-down stretch starting there is.
 * 3. Start the answer with the best stretch needing no replacement.
 * 4. Try replacing each position. If one value can fit between the left
 *    and right neighbors (or a side is missing), join left + 1 + right.
 * 5. Otherwise join the replacement to only one side.
 * 6. Sample check: [1,2,3,1,2] -> 4 and [2,2,2,2,2] -> 5, then submitted
 *    on LeetCode and Accepted (579/579 testcases).
 *
 * Pattern: Prefix and suffix non-decreasing run lengths, try replacing each position
 * Time O(n), Space O(n)
 */
class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] pre = new int[n];
        int[] suf = new int[n];
        for (int i = 0; i < n; i++) {
            pre[i] = (i > 0 && nums[i - 1] <= nums[i]) ? pre[i - 1] + 1 : 1;
        }
        for (int i = n - 1; i >= 0; i--) {
            suf[i] = (i + 1 < n && nums[i] <= nums[i + 1]) ? suf[i + 1] + 1 : 1;
        }
        int ans = 0;
        for (int v : pre) ans = Math.max(ans, v);
        for (int i = 0; i < n; i++) {
            int left = i > 0 ? pre[i - 1] : 0;
            int right = i + 1 < n ? suf[i + 1] : 0;
            if (left == 0 || right == 0 || nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, left + 1 + right);
            } else {
                ans = Math.max(ans, Math.max(left + 1, 1 + right));
            }
        }
        return Math.min(ans, n);
    }
}
