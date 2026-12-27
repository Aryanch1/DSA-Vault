/*
 * LeetCode 3894. Traffic Signal Color (Easy)
 * https://leetcode.com/problems/traffic-signal-color/
 *
 * QUESTION
 * You are given a whole number called timer, which means the seconds left
 * on a traffic signal. Return the word for the signal state: "Green" when
 * timer is exactly 0, "Orange" when timer is exactly 30, "Red" when timer
 * is more than 30 and at most 90, and "Invalid" for every other value.
 * timer is between 0 and 1000.
 *
 * HOW I SOLVED IT (workflow)
 * 1. Check the exact value 0 first, because only 0 means Green.
 * 2. Check the exact value 30 next, because only 30 means Orange. This must
 *    come before the Red range check, because 30 is the edge of that range
 *    and the range starts strictly above 30.
 * 3. Check the Red range: timer more than 30 and timer at most 90.
 * 4. If none of the three rules matched, the value is not a real signal
 *    state, so return Invalid.
 * 5. Sample check: timer = 60 is more than 30 and at most 90, so Red.
 *    timer = 5 matches no rule, so Invalid. Both samples pass, and the
 *    boundary values 0, 30, 90, 91 give Green, Orange, Red, Invalid.
 * 6. LeetCode submission pending Google sign-in approval (prompt 97) on 2026-12-27; solution verified locally against both samples and boundaries.
 *
 * Pattern: Conditional Range Check (exact values first, then one range)
 * Time: O(1), because only a fixed number of comparisons is made.
 * Space: O(1), because no extra storage grows with the input.
 */
class Solution {
    public String trafficSignal(int timer) {
        if (timer == 0) return "Green";
        if (timer == 30) return "Orange";
        if (timer > 30 && timer <= 90) return "Red";
        return "Invalid";
    }
}
