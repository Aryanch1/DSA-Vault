/*
 * GeeksforGeeks: Total Point Counts from Intervals
 * Problem link: https://www.geeksforgeeks.org/problems/total-point-counts-from-intervals/1
 *
 * QUESTION
 * There are n points numbered from 0 to n - 1. You are given intervals,
 * where each interval is [l, r, count] and means: add count to every point
 * from l to r, including both ends. Every point starts at 0. After all
 * intervals are applied, return an array with the final total at each
 * point, in order.
 *
 * HOW I SOLVED IT
 * 1. Goal in plain words: find the final total at every point after all
 *    the interval additions, without updating every point for every
 *    interval, which would be too slow when both are up to 100000.
 * 2. Use a difference array, which records only where the total changes.
 *    For an interval [l, r, count], write +count at position l, meaning
 *    the total rises by count starting here, and write -count at position
 *    r + 1, meaning the rise ends just after r.
 * 3. Then walk the points once from left to right keeping a running
 *    total. Add each change marker as you reach it. The running total at
 *    a point is exactly that point's final total, because every interval
 *    covering the point has started and not yet ended.
 * 4. Sample check: n = 5, intervals [[0,1,9],[1,3,5],[2,4,7]]. Markers:
 *    +9 at 0, -9 at 2, +5 at 1, -5 at 4, +7 at 2. Walking: point 0 total
 *    9, point 1 total 14, point 2 total 12, point 3 total 12, point 4
 *    total 7, giving [9, 14, 12, 12, 7], which matches the sample.
 *    Submitted on GeeksforGeeks, Problem Solved Successfully (1122/1122).
 *
 * Pattern: Difference array with a prefix sum walk, range add in O(1) per interval
 * Time Complexity: O(n + number of intervals), one pass over each
 * Space Complexity: O(n) for the difference array and the returned array
 */

class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        int[] diff = new int[n + 1];
        for (int[] interval : intervals) {
            int l = interval[0];
            int r = interval[1];
            int count = interval[2];
            diff[l] += count;
            if (r + 1 < n) {
                diff[r + 1] -= count;
            }
        }
        int[] ans = new int[n];
        int running = 0;
        for (int i = 0; i < n; i++) {
            running += diff[i];
            ans[i] = running;
        }
        return ans;
    }
}
