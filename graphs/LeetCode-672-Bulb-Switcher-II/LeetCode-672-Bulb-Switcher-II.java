/*
 * LeetCode 672. Bulb Switcher II
 * https://leetcode.com/problems/bulb-switcher-ii/
 *
 * QUESTION:
 * n bulbs start on. Four buttons flip all bulbs, even bulbs, odd bulbs,
 * or bulbs 1, 4, 7, ... . Press exactly `presses` buttons in total.
 * How many different final on/off patterns are possible?
 *
 * HOW I SOLVED IT:
 * 1. The button patterns repeat every 6 bulbs, so only the first 6
 *    bulbs (or fewer) decide the whole pattern. This keeps it small.
 * 2. I write each button as a mask: bits marking which bulbs it flips.
 * 3. I start from the all-on pattern and keep a set of patterns, so
 *    duplicates are counted only once.
 * 4. For each press, I try all four buttons on every pattern. XOR
 *    flips exactly the marked bulbs.
 * 5. Sample check by hand: (1,1) -> 2, (2,1) -> 3, (3,1) -> 4.
 * 6. Submission: pending on 2026-12-25; LeetCode Google sign-in
 *    needed phone approval (prompt 47), so this was not submitted yet.
 *
 * Pattern: state search over reachable patterns, using bit masks
 * Time complexity: O(presses)
 * Space complexity: O(1)
 */

import java.util.HashSet;
import java.util.Set;

class Solution {
    public int flipLights(int n, int presses) {
        int m = Math.min(n, 6);
        int[] masks = new int[4];
        for (int i = 1; i <= m; i++) {
            int bit = 1 << (i - 1);
            masks[0] |= bit;
            if (i % 2 == 0) masks[1] |= bit;
            if (i % 2 == 1) masks[2] |= bit;
            if ((i - 1) % 3 == 0) masks[3] |= bit;
        }
        Set<Integer> current = new HashSet<>();
        current.add((1 << m) - 1);
        for (int p = 0; p < presses; p++) {
            Set<Integer> next = new HashSet<>();
            for (int state : current) {
                for (int mask : masks) next.add(state ^ mask);
            }
            current = next;
        }
        return current.size();
    }
}
