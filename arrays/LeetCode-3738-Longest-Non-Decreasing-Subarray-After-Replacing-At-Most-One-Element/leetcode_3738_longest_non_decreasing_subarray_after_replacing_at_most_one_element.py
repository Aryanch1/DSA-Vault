# 3738. Longest Non-Decreasing Subarray After Replacing at Most One Element
# https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/description/?envType=daily-question&envId=2026-12-16
#
# QUESTION
# Given an array of numbers, you may replace at most one number with any
# value. Find the length of the longest neighboring stretch that never
# goes down (each next number is the same as or bigger than the one before).
#
# HOW I SOLVED IT
# 1. Compute prefix run lengths: for each position, how long the
#    never-going-down stretch ending there is.
# 2. Compute suffix run lengths: for each position, how long the
#    never-going-down stretch starting there is.
# 3. Start the answer with the best stretch needing no replacement.
# 4. Try replacing each position. If one value can fit between the left
#    and right neighbors (or a side is missing), join left + 1 + right.
# 5. Otherwise join the replacement to only one side.
# 6. Sample check: [1,2,3,1,2] -> 4 and [2,2,2,2,2] -> 5, then submitted
#    on LeetCode (Java version) and Accepted (579/579 testcases).
#
# Pattern: Prefix and suffix non-decreasing run lengths, try replacing each position
# Time O(n), Space O(n)


class Solution:
    def longestSubarray(self, nums):
        n = len(nums)
        pre = [1] * n
        suf = [1] * n
        for i in range(n):
            pre[i] = pre[i - 1] + 1 if i > 0 and nums[i - 1] <= nums[i] else 1
        for i in range(n - 1, -1, -1):
            suf[i] = suf[i + 1] + 1 if i + 1 < n and nums[i] <= nums[i + 1] else 1
        ans = max(pre) if pre else 0
        for i in range(n):
            left = pre[i - 1] if i > 0 else 0
            right = suf[i + 1] if i + 1 < n else 0
            if left == 0 or right == 0 or nums[i - 1] <= nums[i + 1]:
                ans = max(ans, left + 1 + right)
            else:
                ans = max(ans, max(left + 1, 1 + right))
        return min(ans, n)
