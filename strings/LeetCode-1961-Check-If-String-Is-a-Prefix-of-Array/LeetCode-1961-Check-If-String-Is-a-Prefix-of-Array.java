/*
 * LeetCode 1961. Check If String Is a Prefix of Array
 * Problem URL: https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/
 *
 * QUESTION
 * Given a target string s and an ordered list of words, can s be made exactly
 * by joining the first k words end to end, in order, for some positive k no
 * larger than the number of words? You may stop after any whole word, but you
 * may not skip a word, reorder words, or stop in the middle of a word.
 * Return true if it can be done and false otherwise.
 *
 * HOW I SOLVED IT
 * 1. Goal in plain words: check whether joining some number of the first
 *    words, whole and in order, gives exactly the target string s.
 * 2. Start with an empty joined string, because no words have been taken yet.
 * 3. Take the words one at a time in order and append each to the joined
 *    string, because only the first k words in order are allowed.
 * 4. After each word, compare the joined length with the length of s.
 * 5. If the lengths are equal, this is the only moment the answer could be
 *    true, so return whether the two strings are identical.
 * 6. If the joined string is already longer than s, it can never shrink
 *    back, so return false right away.
 * 7. If it is still shorter, keep adding the next word.
 * 8. If all words are used and it is still shorter than s, return false.
 * 9. Sample check: s = "iloveleetcode", words = ["i", "love", "leetcode",
 *    "apples"] gives "i", then "ilove", then "iloveleetcode", which matches
 *    s exactly, so true. Submitted on LeetCode in Java and Accepted.
 *
 * Pattern: Build the joined prefix word by word and compare lengths
 * Time Complexity: O(n) where n is the total length of the words checked
 * Space Complexity: O(n) for the joined string being built
 */

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        for (String w : words) {
            sb.append(w);
            if (sb.length() == s.length()) {
                return sb.toString().equals(s);
            }
            if (sb.length() > s.length()) {
                return false;
            }
        }
        return false;
    }
}
