/*
 * LeetCode 1201. Ugly Number III (Medium)
 * https://leetcode.com/problems/ugly-number-iii/
 *
 * QUESTION
 * Given integers n, a, b and c, find the nth positive integer that is
 * divisible by at least one of a, b or c.
 *
 * HOW I SOLVED IT (workflow)
 * 1. Read the question: the nth ugly number is the smallest x with at
 *    least n numbers up to x divisible by a, b or c, so binary search
 *    on the answer.
 * 2. Count how many numbers up to x are divisible by a, b or c with
 *    inclusion-exclusion using their lcms: x/a + x/b + x/c - x/lcm(a,b)
 *    - x/lcm(a,c) - x/lcm(b,c) + x/lcm(a,b,c).
 * 3. Binary search lo = 1, hi = 2e9: if the count at mid is at least n,
 *    the answer is mid or smaller, so hi = mid; otherwise lo = mid + 1.
 * 4. When the search ends, lo is the smallest number with a count of at
 *    least n; return it.
 * 5. Checked against the samples, then submitted.
 *
 * Pattern: Binary search on the answer
 * Time: O(log 10^9)  Space: O(1)
 */

class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a, b), ac = lcm(a, c), bc = lcm(b, c);
        long abc = lcm(ab, c);
        long lo = 1, hi = 2_000_000_000L;
        while (lo < hi) {
            long mid = (lo + hi) / 2;
            long count = mid / a + mid / b + mid / c - mid / ab - mid / ac - mid / bc + mid / abc;
            if (count >= n) hi = mid;
            else lo = mid + 1;
        }
        return (int) lo;
    }
    private long gcd(long x, long y) {
        return y == 0 ? x : gcd(y, x % y);
    }
    private long lcm(long x, long y) {
        return x / gcd(x, y) * y;
    }
}
