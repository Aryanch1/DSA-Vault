/*
 * LeetCode 2104. Sum of Subarray Ranges
 * Problem URL: https://leetcode.com/problems/sum-of-subarray-ranges/
 *
 * QUESTION
 * Given an array nums, a subarray is a non-empty piece of neighbouring
 * elements taken in order. The range of a subarray is its largest element
 * minus its smallest element. Return the sum of the ranges of all subarrays.
 *
 * HOW I SOLVED IT
 * 1. Goal in plain words: add up (largest minus smallest) over every
 *    neighbouring piece of the array, without listing every piece.
 * 2. Split the total: the answer equals the sum of the largest element of
 *    every subarray minus the sum of the smallest element of every subarray,
 *    because each subarray contributes its largest once and its smallest
 *    once with a minus sign.
 * 3. For each position, count in how many subarrays that element is the
 *    chosen largest. Its contribution is its value times that count. Ties
 *    need one owner only, or a subarray with two equal largest values would
 *    be counted twice.
 * 4. The count is a left distance times a right distance: how far the
 *    element can stretch left before a larger-or-equal element takes over,
 *    times how far it can stretch right before a strictly larger element.
 *    Any left edge in the left stretch and any right edge in the right
 *    stretch gives one subarray owned by this element.
 * 5. A monotonic stack (a last in, first out pile kept in sorted order)
 *    finds those stretch limits for all elements in one walk each way:
 *    pop elements the current one blocks, and the element left on top is
 *    the nearest blocking neighbour.
 * 6. Repeat with comparisons flipped to count smallest elements: stretch
 *    left until a smaller-or-equal element, right until a strictly smaller
 *    one.
 * 7. Subtract the smallest total from the largest total, using long values
 *    because the totals overflow a normal int.
 * 8. Sample check: nums = [1, 2, 3]. Largest contributions are 1, 4, 9,
 *    totalling 14. Smallest contributions are 3, 4, 3, totalling 10.
 *    Answer 14 - 10 = 4, matching the sample. Submitted on LeetCode in
 *    Java and Accepted.
 *
 * Pattern: Monotonic stack contribution counting (sum of subarray maximums
 *          minus sum of subarray minimums)
 * Time Complexity: O(n) where n is the number of elements in the array
 * Space Complexity: O(n) for the left distance, right distance, and stack
 */

import java.util.*;

class Solution {
    public long subArrayRanges(int[] nums) {
        return sumOfExtremes(nums, true) - sumOfExtremes(nums, false);
    }

    private long sumOfExtremes(int[] nums, boolean wantMax) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && (wantMax ? nums[stack.peek()] < nums[i]
                                                : nums[stack.peek()] > nums[i])) {
                stack.pop();
            }
            left[i] = stack.isEmpty() ? i + 1 : i - stack.peek();
            stack.push(i);
        }
        stack.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && (wantMax ? nums[stack.peek()] <= nums[i]
                                                : nums[stack.peek()] >= nums[i])) {
                stack.pop();
            }
            right[i] = stack.isEmpty() ? n - i : stack.peek() - i;
            stack.push(i);
        }
        long total = 0;
        for (int i = 0; i < n; i++) {
            total += (long) nums[i] * left[i] * right[i];
        }
        return total;
    }
}
