/*
 * LeetCode 3842. Toggle Light Bulbs
 * Problem URL: https://leetcode.com/problems/toggle-light-bulbs/
 *
 * QUESTION
 * There are 100 bulbs numbered 1 to 100, all starting off. The array bulbs
 * lists flip instructions in order: each number flips that bulb (off becomes
 * on, on becomes off). Return the numbers of the bulbs that are on at the
 * end, in increasing order, or an empty list if none are on.
 *
 * HOW I SOLVED IT
 * 1. Keep one true-or-false switch per bulb number, all starting false (off).
 *    Positions 1 to 100 are used so a bulb number is also its position.
 * 2. For each instruction number, flip that switch. Flipping twice cancels,
 *    so only odd versus even counts matter.
 * 3. Scan bulb numbers 1 to 100 in increasing order and collect the ones
 *    whose switch is on; scanning in order means the answer is already
 *    sorted smallest first.
 * 4. Sample check: [10, 30, 20, 10] gives [20, 30] and [100, 100] gives [].
 *    Both match. Submission on LeetCode was pending Google sign-in approval
 *    on 2026-12-26, so this code is verified locally, not yet Accepted.
 *
 * Pattern: Parity Toggle (Boolean Array)
 * Time Complexity: O(n + 100) - read n instructions once, scan 100 bulbs once.
 * Space Complexity: O(100) - one switch per bulb, plus the answer list.
 */
class Solution {
    public List<Integer> toggleLightBulbs(int[] bulbs) {
        boolean[] on = new boolean[101];
        for (int b : bulbs) {
            on[b] = !on[b];
        }
        List<Integer> ans = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (on[i]) {
                ans.add(i);
            }
        }
        return ans;
    }
}
