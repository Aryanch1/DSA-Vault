// LeetCode 2262. Total Appeal of A String
// https://leetcode.com/problems/total-appeal-of-a-string/
//
// QUESTION
// Given a lowercase string, add up, over every substring (every unbroken piece), how many different letters that substring contains.
//
// HOW I SOLVED IT
// 1. Remember the previous position of each letter, starting with none, written as minus one because positions start at zero.
// 2. Walk through the string from left to right, one letter at a time.
// 3. For the current letter, count the start positions after its previous occurrence up to here; those substrings see this letter as new.
// 4. Count the end positions from here to the end of the string.
// 5. Multiply the start choices by the end choices and add that product to the answer, because this letter adds one different letter to each of those substrings.
// 6. Update the previous position of this letter to here and continue.
// 7. Check the samples: abbca gives 28 and code gives 20, matching the problem statement.
// 8. Submit the solution on LeetCode in Java.
//
// Pattern: Last Occurrence Contribution
// Time: O(n)  Space: O(1)

class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] last = new int[26];
        java.util.Arrays.fill(last, -1);
        long ans = 0;
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            ans += (long) (i - last[c]) * (n - i);
            last[c] = i;
        }
        return ans;
    }
}
