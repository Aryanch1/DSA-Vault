# LeetCode 3872. Longest Arithmetic Sequence After Changing At Most One Element
# https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/
#
# QUESTION:
# Given an array of numbers, you may change at most one number to any whole number, then
# pick a continuous piece where every step changes by the same amount. Return the longest
# such piece you can get.
#
# HOW I SOLVED IT:
# 1. Goal in plain words: find the longest evenly stepping continuous piece after
#    changing at most one number.
# 2. An arithmetic piece means each step adds the same amount, called the difference.
#    Example: 9, 7, 5 steps by minus 2 each time.
# 3. First record, for every position, how long the evenly stepping piece ending there
#    is. This is the left run. Why: if the changed number sits right after it, this whole
#    run can be reused.
# 4. Do the same from the right for pieces starting at each position. This is the right
#    run.
# 5. Any existing evenly stepping piece can grow by one: change the neighbour next to it
#    to continue the same step. So best run length plus one is always a candidate.
# 6. Now try every position as the one changed number in the middle. The numbers on both
#    sides stay fixed, so the step is forced by either side.
# 7. The changed number can bridge the left run and the right run only when both sides
#    use the same step and the fixed neighbours are exactly two steps apart, leaving room
#    for the changed value in between.
# 8. Also check bridging a full run on one side with just one fixed number on the other
#    side, using the same two steps apart test. Why: that single number may already fit
#    the pattern once the middle is fixed.
# 9. Keep the largest length found, never larger than the whole array.
# 10. Sample check: 9, 7, 5, 10, 1. The left run 9, 7, 5 steps by minus 2, and 1 is two
#    steps below 5, so changing 10 to 3 gives length 5. Submitted on LeetCode in Java.
#
# Pattern: Arrays: left and right arithmetic runs, bridge one changed element
# Complexity: Time O(n), Space O(n)
#
class Solution:
    def longestArithmetic(self, nums):
        n = len(nums)
        if n <= 3:
            return n
        pref = [1] * n
        suff = [1] * n
        for i in range(1, n):
            if i >= 2 and nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]:
                pref[i] = pref[i - 1] + 1
            else:
                pref[i] = 2
        for i in range(n - 2, -1, -1):
            if i + 2 < n and nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]:
                suff[i] = suff[i + 1] + 1
            else:
                suff[i] = 2
        ans = 3
        for v in pref:
            ans = max(ans, v + 1)
        for k in range(1, n - 1):
            if pref[k - 1] >= 2:
                d = nums[k - 1] - nums[k - 2]
                if nums[k + 1] - nums[k - 1] == 2 * d:
                    ans = max(ans, pref[k - 1] + 2)
            if suff[k + 1] >= 2:
                d = nums[k + 2] - nums[k + 1]
                if nums[k + 1] - nums[k - 1] == 2 * d:
                    ans = max(ans, suff[k + 1] + 2)
            if pref[k - 1] >= 2 and suff[k + 1] >= 2:
                dl = nums[k - 1] - nums[k - 2]
                dr = nums[k + 2] - nums[k + 1]
                if dl == dr and nums[k + 1] - nums[k - 1] == 2 * dl:
                    ans = max(ans, pref[k - 1] + suff[k + 1] + 1)
        return min(n, ans)
