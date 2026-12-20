"""
LeetCode 2104. Sum of Subarray Ranges
Problem URL: https://leetcode.com/problems/sum-of-subarray-ranges/

QUESTION
Given an array nums, a subarray is a non-empty piece of neighbouring
elements taken in order. The range of a subarray is its largest element
minus its smallest element. Return the sum of the ranges of all subarrays.

HOW I SOLVED IT
1. Goal in plain words: add up (largest minus smallest) over every
   neighbouring piece of the array, without listing every piece.
2. Split the total: the answer equals the sum of the largest element of
   every subarray minus the sum of the smallest element of every subarray,
   because each subarray contributes its largest once and its smallest
   once with a minus sign.
3. For each position, count in how many subarrays that element is the
   chosen largest. Its contribution is its value times that count. Ties
   need one owner only, or a subarray with two equal largest values would
   be counted twice.
4. The count is a left distance times a right distance: how far the
   element can stretch left before a larger-or-equal element takes over,
   times how far it can stretch right before a strictly larger element.
   Any left edge in the left stretch and any right edge in the right
   stretch gives one subarray owned by this element.
5. A monotonic stack (a last in, first out pile kept in sorted order)
   finds those stretch limits for all elements in one walk each way:
   pop elements the current one blocks, and the element left on top is
   the nearest blocking neighbour.
6. Repeat with comparisons flipped to count smallest elements: stretch
   left until a smaller-or-equal element, right until a strictly smaller
   one.
7. Subtract the smallest total from the largest total.
8. Sample check: nums = [1, 2, 3]. Largest contributions are 1, 4, 9,
   totalling 14. Smallest contributions are 3, 4, 3, totalling 10.
   Answer 14 - 10 = 4, matching the sample. Submitted on LeetCode in
   Java and Accepted; this is the same solution in Python.

Pattern: Monotonic stack contribution counting (sum of subarray maximums
         minus sum of subarray minimums)
Time Complexity: O(n) where n is the number of elements in the array
Space Complexity: O(n) for the left distance, right distance, and stack
"""


class Solution:
    def subArrayRanges(self, nums: list[int]) -> int:
        return self._sum_of_extremes(nums, True) - self._sum_of_extremes(nums, False)

    def _sum_of_extremes(self, nums: list[int], want_max: bool) -> int:
        n = len(nums)
        left = [0] * n
        right = [0] * n
        stack: list[int] = []
        for i in range(n):
            while stack and (
                nums[stack[-1]] < nums[i] if want_max else nums[stack[-1]] > nums[i]
            ):
                stack.pop()
            left[i] = i + 1 if not stack else i - stack[-1]
            stack.append(i)
        stack.clear()
        for i in range(n - 1, -1, -1):
            while stack and (
                nums[stack[-1]] <= nums[i] if want_max else nums[stack[-1]] >= nums[i]
            ):
                stack.pop()
            right[i] = n - i if not stack else stack[-1] - i
            stack.append(i)
        return sum(nums[i] * left[i] * right[i] for i in range(n))
