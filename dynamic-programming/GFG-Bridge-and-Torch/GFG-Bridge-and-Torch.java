/*
 * GeeksforGeeks. Bridge and Torch
 * Problem URL: https://www.geeksforgeeks.org/problems/bridge-and-torch-problem/1
 *
 * QUESTION
 * n people stand on one side of a bridge at night with a single torch.
 * Each person has a crossing time, and all times are different. The bridge
 * holds at most two people at a time, nobody can cross without the torch,
 * and when two people cross together they move at the slower person's
 * pace, so the crossing takes the larger of their two times. Someone must
 * carry the torch back whenever people are still waiting. Find the
 * smallest possible total time for everyone to reach the other side.
 *
 * HOW I SOLVED IT
 * 1. Sort the crossing times from fastest to slowest. After sorting, the
 *    two fastest people are at the front and the slowest people are at the
 *    back, which is all the structure the decision needs.
 * 2. Handle the tiny cases directly: one person crosses alone in their own
 *    time; two people cross together at the slower pace; three people take
 *    fastest plus second fastest plus slowest (the two fastest cross, the
 *    fastest returns with the torch, then the fastest escorts the slowest).
 * 3. For four or more people, think about the slowest person still waiting.
 *    There are only two sensible ways to get that person across for good.
 *    Option A, the ferry: the fastest person escorts the slowest across and
 *    returns with the torch, costing slowest plus fastest, and then the
 *    remaining people (one fewer) still have to cross.
 * 4. Option B, the shuttle: the two fastest cross together, the fastest
 *    returns, the two slowest cross together (the second slowest hides
 *    inside the slowest person's time and costs nothing extra), and the
 *    second fastest returns with the torch. This costs second fastest plus
 *    fastest plus slowest plus second fastest, and then the remaining
 *    people (two fewer) still have to cross.
 * 5. Build the answer up from small groups to the full group, always taking
 *    the cheaper of the two options. This is dynamic programming: solving
 *    small versions of the problem first and reusing their answers. Only
 *    the answers for one-fewer and two-fewer people are needed, so two
 *    variables are enough. Long arithmetic is used internally so large
 *    inputs cannot overflow.
 * 6. Sample check: times = [1, 2, 5, 8]. The shuttle wins: 1 and 2 cross
 *    (2), 1 returns (1), 5 and 8 cross (8), 2 returns (2), 1 and 2 cross
 *    (2), total 15, matching the sample output. The second sample
 *    [10, 20, 30] gives 10 + 20 + 30 = 60, also matching.
 * 7. Submitted on GeeksforGeeks in Java (see the daily log for the verdict).
 *
 * Pattern: Sorting plus Dynamic Programming (cheaper of ferry vs shuttle)
 * Time Complexity: O(n log n), because sorting dominates; the build-up
 * loop itself is a single linear pass.
 * Space Complexity: O(1) extra space beyond the sorted array, because only
 * two running answers are kept.
 */
class Solution {
    public int minTime(int[] times) {
        java.util.Arrays.sort(times);
        int n = times.length;
        if (n == 1) return times[0];
        if (n == 2) return times[1];
        long dpPrev2 = times[1];
        long dpPrev1 = (long) times[0] + times[1] + times[2];
        if (n == 3) return (int) dpPrev1;
        for (int i = 4; i <= n; i++) {
            long ferry = dpPrev1 + times[0] + times[i - 1];
            long shuttle = dpPrev2 + times[0] + 2L * times[1] + times[i - 1];
            long cur = Math.min(ferry, shuttle);
            dpPrev2 = dpPrev1;
            dpPrev1 = cur;
        }
        return (int) dpPrev1;
    }
}
