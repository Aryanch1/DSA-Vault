/*
 * LeetCode 3884. First Matching Character From Both Ends (Easy)
 * https://leetcode.com/problems/first-matching-character-from-both-ends/
 *
 * QUESTION
 * Given a string s, return the smallest index i such that the character at
 * position i equals the character at the mirrored position n - 1 - i.
 * If no such index exists, return -1.
 *
 * HOW I SOLVED IT (workflow)
 * 1. Read the question and notice every index is compared with its mirror
 *    from the other end, so this is a two pointers shape.
 * 2. The answer must be the SMALLEST such index, so a single left to right
 *    scan is enough; the first match found is the answer, no sorting or
 *    extra storage needed.
 * 3. Walk i from 0 to n - 1, compare s[i] with s[n - 1 - i]; return i on
 *    the first equality.
 * 4. If the scan finishes with no match, return -1.
 * 5. Checked against the samples, then submitted.
 *
 * Pattern: two pointers walking in from both ends.
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == s.charAt(n - 1 - i)) return i;
        }
        return -1;
    }
}
