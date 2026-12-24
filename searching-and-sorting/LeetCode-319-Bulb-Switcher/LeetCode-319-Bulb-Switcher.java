// LeetCode 319. Bulb Switcher
// https://leetcode.com/problems/bulb-switcher/
//
// QUESTION
// There are n bulbs, all off at the start. In round 1 every bulb is turned on,
// in round 2 every second bulb is toggled, in round 3 every third bulb is
// toggled, and so on up to round n, which toggles only the last bulb.
// Toggling means turning an off bulb on and an on bulb off.
// Return how many bulbs are on after all n rounds.
//
// HOW I SOLVED IT
// 1. Bulb number k is toggled once for each round number that divides k exactly,
//    so it is toggled as many times as k has divisors.
// 2. A bulb ends on only when it was toggled an odd number of times,
//    because it starts off and every toggle flips it.
// 3. Divisors normally come in pairs, like 2 and 6 for 12, so most numbers
//    have an even count of divisors and end off.
// 4. The only exception is a perfect square, like 9 = 3 x 3, where the middle
//    divisor pairs with itself, giving an odd count, so square bulbs end on.
// 5. So the answer is simply how many perfect squares are at most n,
//    which is the whole number part of the square root of n.
// 6. Check the samples: n = 3 gives square root about 1.73, whole part 1;
//    n = 0 gives 0; n = 1 gives 1. All three match the problem statement.
// 7. Submit the solution on LeetCode in Java.
//
// Pattern: Perfect Squares (Math)
// Time: O(1)  Space: O(1)

class Solution {
    public int bulbSwitch(int n) {
        return (int) Math.sqrt(n);
    }
}
