/*
 * Problem: 2295. Replace Elements in an Array
 * URL: https://leetcode.com/problems/replace-elements-in-an-array/
 *
 * QUESTION
 * Given an array of distinct numbers and a list of operations, each operation
 * says replace one value with a new value. Apply all operations in order and
 * return the final array.
 *
 * HOW I SOLVED IT
 * 1. Record the index (position) of every value in a hash map.
 * 2. For each operation, look up the old value's index in the map.
 * 3. Put the new value at that index and update the map.
 * 4. After all operations, return the array.
 * 5. Sample check: [1,2,4,6] with [[1,3],[4,7],[6,1]] gives [3,2,7,1]. Submitted.
 *
 * Pattern: Arrays (Hash Map)
 * Time Complexity: O(n + m)
 * Space Complexity: O(n)
 */

import java.util.*;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> pos = new HashMap<>();
        for (int i = 0; i < nums.length; i++) pos.put(nums[i], i);
        for (int[] op : operations) {
            int idx = pos.remove(op[0]);
            nums[idx] = op[1];
            pos.put(op[1], idx);
        }
        return nums;
    }
}
