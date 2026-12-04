/*
 * LeetCode 3884. First Matching Character From Both Ends (Easy)
 * https://leetcode.com/problems/first-matching-character-from-both-ends/
 *
 * Return the smallest index i such that s[i] == s[n - 1 - i], or -1 if none.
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
