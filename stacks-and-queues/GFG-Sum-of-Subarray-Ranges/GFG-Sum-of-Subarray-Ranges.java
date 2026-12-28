/*
 * Problem: Sum of Subarray Ranges (Medium)
 * URL: https://www.geeksforgeeks.org/problems/sum-of-subarray-ranges--102202/1
 *
 * QUESTION
 * Given an array of numbers, look at every subarray. A subarray is a
 * continuous slice of the array, for example the middle three numbers.
 * For each subarray, compute its range, which means its largest number
 * minus its smallest number. Add up the ranges of all subarrays and
 * return that total.
 *
 * HOW I SOLVED IT
 * 1. The total we want equals (the sum of the largest number of every
 *    subarray) minus (the sum of the smallest number of every subarray).
 *    So instead of visiting every subarray, I count, for each position,
 *    in how many subarrays that position's value is the largest, and in
 *    how many it is the smallest.
 * 2. A value stays the largest of a subarray until the subarray grows to
 *    include a bigger value. So for each position I find how far left
 *    and how far right I can extend before hitting a bigger value.
 *    Multiplying the left choices by the right choices gives the number
 *    of subarrays where this position is the largest. I find these
 *    borders for all positions in one pass with a monotonic stack,
 *    which is a stack (a last in, first out list) kept in decreasing
 *    order so the nearest bigger value is always easy to see.
 * 3. I do the same pass again for the smallest value, this time with
 *    the stack kept in increasing order, and subtract those counts.
 * 4. When equal values appear, one side uses a strict comparison and
 *    the other side does not, so each subarray is counted exactly once
 *    and never twice.
 * 5. Sample check: arr = [1, 2, 3] gives 4, and arr = [1, 3, 3] gives 4.
 *    Submitted.
 *
 * Pattern: Stacks and Queues (Monotonic Stack)
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

class Solution {
    public int subarrayRanges(int[] arr) {
        int n = arr.length;
        long total = 0;
        int[] stack = new int[n + 1];
        int top = -1;
        for (int i = 0; i <= n; i++) {
            while (top >= 0 && (i == n || arr[stack[top]] < arr[i])) {
                int j = stack[top--];
                int left = top >= 0 ? stack[top] : -1;
                total += (long) arr[j] * (j - left) * (i - j);
            }
            stack[++top] = i;
        }
        top = -1;
        for (int i = 0; i <= n; i++) {
            while (top >= 0 && (i == n || arr[stack[top]] > arr[i])) {
                int j = stack[top--];
                int left = top >= 0 ? stack[top] : -1;
                total -= (long) arr[j] * (j - left) * (i - j);
            }
            stack[++top] = i;
        }
        return (int) total;
    }
}
