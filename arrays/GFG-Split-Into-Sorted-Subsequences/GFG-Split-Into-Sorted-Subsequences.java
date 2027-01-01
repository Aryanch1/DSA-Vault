/*
 * GeeksforGeeks. Split into Sorted Subsequences
 * Problem URL: https://www.geeksforgeeks.org/problems/split-into-subsequences/1
 *
 * QUESTION
 * Given an array of integers, split all of its elements into groups
 * called subsequences. A subsequence keeps the original order of the
 * elements but may skip some of them. Every group must be strictly
 * decreasing, which means each number in a group is smaller than the
 * number before it in that group. Return the smallest possible number
 * of groups.
 *
 * HOW I SOLVED IT
 * 1. For each group, only its last number matters for placing the next
 *    number. That last number is called the tail of the group.
 * 2. Keep all group tails in a sorted map that also counts repeats,
 *    because two groups can end with the same number.
 * 3. For each new number, look for the smallest tail that is bigger
 *    than the number. That group can accept the number, because the
 *    number is smaller than its tail, so the group stays decreasing.
 * 4. Choosing the smallest fitting tail is the key choice: it keeps
 *    the bigger tails free, because a bigger tail can accept more
 *    future numbers than a smaller tail can.
 * 5. If no tail is bigger than the number, no existing group can take
 *    it, so start a new group with this number.
 * 6. After placing a number, its value becomes the new tail of its
 *    group, replacing the old tail.
 * 7. Sample check: [3, 5, 1, 2]. 3 starts a group, 5 cannot follow 3
 *    so it starts a second group, 1 joins the group ending in 3, and 2
 *    joins the group ending in 5. That gives 2 groups, [3, 1] and
 *    [5, 2], which matches the sample. Then I submitted this code on
 *    GeeksforGeeks.
 *
 * PATTERN
 * Greedy with a sorted multiset of group tails (the same idea as
 * patience sorting: always extend the group that fits most tightly).
 *
 * COMPLEXITY
 * Time: O(n log n), because each of the n numbers does one sorted-map
 * lookup and update, and each of those costs O(log n).
 * Space: O(n), because in the worst case every number starts its own
 * group, so up to n tails are stored.
 */

class Solution {
    public int minDecreasingSub(ArrayList<Integer> arr) {
        java.util.TreeMap<Integer, Integer> tails = new java.util.TreeMap<>();
        int count = 0;
        for (int x : arr) {
            Integer key = tails.higherKey(x);
            if (key == null) {
                count++;
            } else {
                int c = tails.get(key);
                if (c == 1) {
                    tails.remove(key);
                } else {
                    tails.put(key, c - 1);
                }
            }
            tails.merge(x, 1, Integer::sum);
        }
        return count;
    }
}
