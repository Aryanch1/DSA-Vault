/*
 * GeeksforGeeks. Minimize the Heights
 * Problem URL: https://www.geeksforgeeks.org/problems/minimize-the-heights3351/1
 *
 * QUESTION
 * Given the heights of n towers in arr and a positive integer k, change every
 * tower exactly once: either raise it by k or lower it by k. No tower may end
 * up with a negative height. Return the smallest possible difference between
 * the tallest and the shortest tower after all changes.
 *
 * HOW I SOLVED IT
 * 1. Goal in plain words: choose raise-by-k or lower-by-k for every tower,
 *    never going negative, so the tallest and shortest final heights are as
 *    close together as possible.
 * 2. Sort the heights from smallest to largest. In a good answer the short
 *    towers are raised and the tall towers are lowered, so after sorting
 *    there is one split point where raising stops and lowering begins.
 * 3. Start with a safe answer: tallest minus shortest before any change,
 *    because raising every tower by k keeps that same difference.
 * 4. Try every split point i: towers before i are raised by k, towers from
 *    i onward are lowered by k.
 * 5. Skip a split if lowering tower i would make it negative, because
 *    negative heights are forbidden.
 * 6. The new shortest height is the smaller of arr[0] + k (smallest raised)
 *    and arr[i] - k (first lowered); those are the only two candidates.
 * 7. The new tallest height is the larger of arr[i-1] + k (last raised) and
 *    arr[n-1] - k (tallest lowered).
 * 8. Keep the smallest tallest-minus-shortest over all splits.
 * 9. Sample check: k = 2, arr = [1, 5, 8, 10]. Split after the first tower:
 *    heights become [3, 3, 6, 8], difference 8 - 3 = 5, and no split does
 *    better. Submitted on GeeksforGeeks in Java and accepted.
 *
 * Pattern: Sort, then try every split point between raised and lowered towers
 * Time Complexity: O(n log n) for sorting, then one O(n) pass
 * Space Complexity: O(1) extra space beyond the sorted array
 */

class Solution {
    public int getMinDiff(int[] arr, int k) {
        java.util.Arrays.sort(arr);
        int n = arr.length;
        int ans = arr[n - 1] - arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i] - k < 0) continue;
            int lo = Math.min(arr[0] + k, arr[i] - k);
            int hi = Math.max(arr[i - 1] + k, arr[n - 1] - k);
            ans = Math.min(ans, hi - lo);
        }
        return ans;
    }
}
