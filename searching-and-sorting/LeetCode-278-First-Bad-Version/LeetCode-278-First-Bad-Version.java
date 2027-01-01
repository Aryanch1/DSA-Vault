/*
 * LeetCode 278. First Bad Version
 * Problem URL: https://leetcode.com/problems/first-bad-version/
 *
 * QUESTION
 * Versions are numbered 1 to n. One version is the first bad one, and
 * that version plus every later version are bad, while earlier versions
 * are good. A helper called isBadVersion(version) tells whether one
 * version is bad. Find and return the first bad version while checking
 * as few versions as possible.
 *
 * HOW I SOLVED IT
 * 1. Keep a range of versions that could still hold the first bad one.
 *    At the start the range is the whole list, from 1 to n.
 * 2. Check the version in the middle of the range.
 * 3. If the middle version is bad, the first bad version is the middle
 *    one or earlier, so shrink the range to end at the middle.
 * 4. If the middle version is good, the first bad version is after the
 *    middle, so shrink the range to start just after the middle.
 * 5. Repeat until only one version is left in the range. That version
 *    is the first bad one.
 * 6. Sample check: n = 5 and the first bad version is 4. The middle of
 *    1 to 5 is 3, which is good, so the range becomes 4 to 5. The
 *    middle is 4, which is bad, so the range becomes just 4. Answer 4,
 *    which matches the sample. Then I submitted this code on LeetCode.
 *
 * PATTERN
 * Binary Search (halving a sorted range, here good versions then bad
 * versions, to find the boundary between them).
 *
 * COMPLEXITY
 * Time: O(log n), because each check halves the range.
 * Space: O(1), because only two edge markers are stored.
 */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int lo = 1;
        int hi = n;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (isBadVersion(mid)) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }
}
