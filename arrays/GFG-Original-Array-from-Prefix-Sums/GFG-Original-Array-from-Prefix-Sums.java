/*
 * GeeksforGeeks: Original Array from Prefix Sums
 * Problem link: https://www.geeksforgeeks.org/problems/original-array-from-prefix-sums/1
 *
 * QUESTION
 * You are given an array presum[] of prefix sums. A prefix sum at position i
 * is the total of the first i + 1 elements of some original array arr[], so
 * presum[0] is just arr[0], presum[1] is arr[0] + arr[1], and so on.
 * Reconstruct and return the original array arr[].
 *
 * HOW I SOLVED IT
 * 1. The first prefix sum contains only the first original element, so
 *    arr[0] is exactly presum[0].
 * 2. Every later prefix sum is the previous prefix sum plus one new
 *    original element, because going from the first i elements to the
 *    first i + 1 elements adds exactly arr[i] to the total.
 * 3. So each original element is recovered by subtraction:
 *    arr[i] = presum[i] - presum[i - 1]. The shared part of the two totals
 *    cancels out and leaves only the new element.
 * 4. Walk the array once from left to right, applying that subtraction at
 *    every position and collecting the results in order.
 * 5. Sample check: presum = [1, 3, 6, 10]. arr[0] = 1, arr[1] = 3 - 1 = 2,
 *    arr[2] = 6 - 3 = 3, arr[3] = 10 - 6 = 4, giving [1, 2, 3, 4], which
 *    matches the sample. Submitted on GeeksforGeeks.
 *
 * Pattern: Prefix sums, recovering each element as the difference of neighbouring prefix sums
 * Time Complexity: O(n), one pass over the array
 * Space Complexity: O(1) extra space apart from the returned array
 */

class Solution {
    public ArrayList<Integer> decodeArray(int[] presum) {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(presum[0]);
        for (int i = 1; i < presum.length; i++) {
            arr.add(presum[i] - presum[i - 1]);
        }
        return arr;
    }
}
