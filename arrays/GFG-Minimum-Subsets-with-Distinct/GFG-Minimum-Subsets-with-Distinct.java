/*
 * GeeksforGeeks. Minimum Subsets with Distinct (Easy)
 * https://www.geeksforgeeks.org/problems/minimum-subsets-with-distinct-elements/1
 *
 * QUESTION
 * Given an array of whole numbers, split all of its elements into groups
 * (subsets) so that no group contains the same number twice. Every element
 * must be placed in exactly one group. Use as few groups as possible and
 * return that smallest possible number of groups.
 *
 * HOW I SOLVED IT (workflow)
 * 1. Count how many times each value appears in the array. A hash map
 *    (a lookup table from value to count) does this in one pass.
 * 2. Notice the key fact: if a value appears k times, those k copies must
 *    all sit in different groups, because a group cannot repeat a value.
 *    So we need at least k groups for that value.
 * 3. The value that appears most often forces the most groups, so the
 *    answer is at least the largest count of any single value.
 * 4. That many groups is also enough: put the first copy of every value
 *    in group 1, the second copy of every value in group 2, and so on.
 *    No group repeats a value, so the largest count is achievable.
 * 5. Therefore the answer is exactly the maximum frequency of any value.
 * 6. Sample check: [1, 2, 3, 4] has every value once, so the answer is 1.
 *    [1, 2, 3, 3] has 3 appearing twice, so the answer is 2. Both samples
 *    pass.
 * 7. Submitted on GeeksforGeeks in Java (see the daily log for the verdict).
 *
 * Pattern: Frequency Counting (maximum frequency decides the answer)
 * Time: O(n), because each array element is counted exactly once.
 * Space: O(n), because in the worst case every element is different and
 * the map stores one entry per element.
 */
class Solution {
    public int minSubsets(int[] arr) {
        java.util.HashMap<Integer, Integer> freq = new java.util.HashMap<>();
        int best = 0;
        for (int x : arr) {
            int c = freq.merge(x, 1, Integer::sum);
            if (c > best) best = c;
        }
        return best;
    }
}
