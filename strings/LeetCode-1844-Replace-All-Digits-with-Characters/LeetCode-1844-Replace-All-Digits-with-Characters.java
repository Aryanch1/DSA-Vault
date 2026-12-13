/*
 * LeetCode 1844 - Replace All Digits with Characters
 * Problem URL: https://leetcode.com/problems/replace-all-digits-with-characters/
 *
 * QUESTION:
 * You are given a string where letters sit at even positions (0, 2, 4, ...) and
 * digits sit at odd positions (1, 3, 5, ...). For every digit, look at the letter
 * right before it and move that many steps forward in the alphabet. Replace the
 * digit with the letter you land on. Return the string after every digit has
 * been replaced. The problem promises the result never goes past the letter z.
 *
 * HOW I SOLVED IT:
 * 1. Copy the string into a character array so single positions can be changed.
 * 2. Visit only the odd positions, which are exactly where the digits sit.
 * 3. At each odd position, take the letter just before it and add the digit value
 *    to it. Adding a number to a character moves it that many letters forward.
 * 4. Store the new letter back into the same position, replacing the digit.
 * 5. After the loop, turn the character array back into a string and return it.
 * 6. Sample check: "a1c1e1" becomes "abcdef" and "a1b2c3d4e" becomes
 *    "abbdcfdhe", both matching the expected outputs. The solution was then
 *    submitted on LeetCode.
 *
 * Pattern: Strings (simple simulation, one left to right pass)
 * Time Complexity: O(n), where n is the length of the string - each position is visited once.
 * Space Complexity: O(n) for the character array copy of the string.
 */

class Solution {
    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();
        for (int i = 1; i < chars.length; i += 2) {
            int shift = chars[i] - '0';
            chars[i] = (char) (chars[i - 1] + shift);
        }
        return new String(chars);
    }
}
