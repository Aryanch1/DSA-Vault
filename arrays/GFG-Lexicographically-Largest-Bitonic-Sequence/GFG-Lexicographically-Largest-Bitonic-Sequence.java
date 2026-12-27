/*
 * GeeksforGeeks. Lexicographically Largest Bitonic Sequence (Easy)
 * https://www.geeksforgeeks.org/problems/lexicographically-largest-bitonic-sequence--104046/1
 *
 * QUESTION
 * Given whole numbers n, l and r, build the lexicographically largest
 * bitonic sequence of length n using only values from l to r. Bitonic
 * means the sequence first strictly increases, reaches exactly one peak
 * (the highest point), and then strictly decreases. Strictly means every
 * step must really go up or really go down, never stay equal. Both the
 * increasing part and the decreasing part must contain at least two
 * elements, counting the shared peak, so the peak cannot be the first or
 * the last element. Lexicographically largest means we compare sequences
 * from the first element onward and prefer the one whose first different
 * element is bigger, like dictionary order but preferring bigger numbers.
 * If no such sequence exists, return [-1].
 *
 * HOW I SOLVED IT (workflow)
 * 1. Count how many different values are available: m = r - l + 1. Each
 *    side of the mountain uses strictly changing values, so each side can hold
 *    at most m elements. The peak is shared, so the longest possible
 *    sequence has length 2 * m - 1. If n is bigger than that, return [-1].
 * 2. Put the peak at the largest allowed value r, because a higher peak
 *    lets every other element be as large as possible too.
 * 3. Choose the peak position p (counting from 0) as small as possible,
 *    because a peak near the start makes the first element large. The
 *    decreasing side after the peak can hold at most m elements, so p must
 *    be at least n - m, and the peak needs at least one element before it,
 *    so p is the larger of 1 and n - m.
 * 4. Fill the increasing side with consecutive values ending at r, namely
 *    r - p, r - p + 1, up to r. Consecutive values make the first element
 *    as large as it can be for that peak position.
 * 5. Fill the decreasing side with r - 1, r - 2, and so on. Values may
 *    repeat across the two sides, which the rules allow.
 * 6. Sample check: n = 5, l = 3, r = 10 gives p = 1 and [9, 10, 9, 8, 7].
 *    n = 7, l = 2, r = 5 gives p = 3 and [2, 3, 4, 5, 4, 3, 2].
 *    n = 6, l = 1, r = 3 has m = 3, longest length 5, so [-1]. All samples
 *    pass, and small cases were also checked against brute force.
 * 7. Submitted on GeeksforGeeks in Java (see the daily log for the verdict).
 *
 * Pattern: Lexicographically Largest Bitonic Construction (peak placement)
 * Time: O(n), because each of the n answer elements is written once.
 * Space: O(n), because the answer array holds n elements.
 */
class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        long m = (long) r - l + 1;
        if (n > 2 * m - 1) {
            return new int[]{-1};
        }
        int p = (int) Math.max(1L, n - m);
        int[] ans = new int[n];
        for (int i = 0; i <= p; i++) {
            ans[i] = r - p + i;
        }
        for (int i = p + 1; i < n; i++) {
            ans[i] = r - (i - p);
        }
        return ans;
    }
}
