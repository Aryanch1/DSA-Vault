/*
 * LeetCode 2053. Kth Distinct String in an Array
 * Problem URL: https://leetcode.com/problems/kth-distinct-string-in-an-array/
 *
 * QUESTION
 * A distinct string is a string that appears exactly once in the array.
 * Given the array of strings arr and a whole number k, return the kth
 * distinct string in the order the strings appear in arr. If there are
 * fewer than k distinct strings, return an empty string.
 *
 * HOW I SOLVED IT
 * 1. Walk the array once and count how many times each string appears,
 *    storing the counts in a hash map (a lookup table from string to count).
 *    This is needed because "distinct" is defined by the total count, which
 *    we only know after seeing the whole array.
 * 2. Walk the array a second time, in the original order, because the
 *    problem ranks distinct strings by where they appear.
 * 3. Whenever a string has count exactly 1, it is the next distinct string,
 *    so count down k by 1.
 * 4. The moment the countdown reaches 0, that string is the kth distinct
 *    string, so return it.
 * 5. If the second walk ends without the countdown reaching 0, there were
 *    fewer than k distinct strings, so return an empty string.
 * 6. Sample check: arr = ["d","b","c","b","c","a"], k = 2. Counts are
 *    d:1, b:2, c:2, a:1. The distinct strings in order are "d" then "a",
 *    so the 2nd one, "a", is returned, matching the sample output.
 * 7. Submitted on LeetCode in Java and accepted (see the daily log).
 *
 * Pattern: Frequency Counting with a Hash Map (two passes)
 * Time Complexity: O(n), because the array is walked twice and each hash
 * map operation takes constant time on average.
 * Space Complexity: O(n), because in the worst case every string is
 * different and the map stores one entry per string.
 */
import java.util.HashMap;
import java.util.Map;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> freq = new HashMap<>();
        for (String s : arr) {
            freq.merge(s, 1, Integer::sum);
        }
        for (String s : arr) {
            if (freq.get(s) == 1 && --k == 0) {
                return s;
            }
        }
        return "";
    }
}
