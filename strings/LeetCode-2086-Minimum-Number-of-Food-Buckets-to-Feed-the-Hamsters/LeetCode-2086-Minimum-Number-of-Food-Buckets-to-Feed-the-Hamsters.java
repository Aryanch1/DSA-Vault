/*
 * LeetCode 2086. Minimum Number of Food Buckets to Feed the Hamsters (Medium)
 * https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/
 *
 * QUESTION
 * Given a string where H means a hamster sits at that position and a dot
 * means the position is empty, place food buckets only on empty positions.
 * A hamster is fed when a bucket sits immediately to its left or right.
 * Return the minimum number of buckets that feeds every hamster, or -1
 * when some hamster can never be fed.
 *
 * HOW I SOLVED IT (workflow)
 * 1. Walk the string left to right, remembering where buckets were placed.
 * 2. Skip a hamster that already has a bucket on its left; it is fed.
 * 3. Otherwise place the bucket on its right when that spot is empty,
 *    because a right side bucket can also feed the next hamster.
 * 4. If the right spot cannot be used, place the bucket on the left when
 *    that spot is empty and free.
 * 5. If neither side works, return -1: the hamster can never be fed.
 * 6. Sample check: "H..H" gives 2, ".H.H." gives 1, ".HHH." gives -1.
 *    All three samples pass, then the solution was submitted.
 *
 * Pattern: Greedy, One Pass Scan
 * Time: O(n), where n is the length of the string
 * Space: O(n), for the list remembering bucket positions
 */
class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        boolean[] bucket = new boolean[n];
        int ans = 0;
        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                if (i > 0 && bucket[i - 1]) continue;
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    bucket[i + 1] = true;
                    ans++;
                } else if (i > 0 && hamsters.charAt(i - 1) == '.' && !bucket[i - 1]) {
                    bucket[i - 1] = true;
                    ans++;
                } else {
                    return -1;
                }
            }
        }
        return ans;
    }
}
