"""
LeetCode 3732 - Maximum Product of Three Elements After One Replacement
URL: https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/

QUESTION:
Given an integer array nums, you must replace exactly one element with any
integer in [-100000, 100000]. After that, choose any three distinct indices
and multiply their values. Return the maximum possible product.

HOW I SOLVED IT:
1. The replaced element should use the biggest allowed size, 100000, and we
   can pick its sign freely, so the final product can always be made positive.
2. Because the sign is free, only the sizes (absolute values) of the other
   two chosen elements matter, not their signs.
3. So keep the two largest absolute values in the array: walk through once,
   tracking the largest and the second largest absolute value.
4. The answer is largest * second * 100000. If the second largest is 0,
   the answer is 0 automatically.
5. Sample check: [-5, 7, 0] -> sizes 7 and 5 -> 7 * 5 * 100000 = 3500000.
   [-4, -2, -1, -3] -> 4 * 3 * 100000 = 1200000. [0, 10, 0] -> 0.
6. Submitted on LeetCode in Java and accepted (821/821 test cases); this
   Python version uses the same logic.

Pattern: Greedy - keep the two largest absolute values
Time complexity: O(n)
Space complexity: O(1)
"""

from typing import List


class Solution:
    def maxProduct(self, nums: List[int]) -> int:
        largest = 0
        second = 0
        for x in nums:
            a = abs(x)
            if a > largest:
                second = largest
                largest = a
            elif a > second:
                second = a
        return largest * second * 100000
