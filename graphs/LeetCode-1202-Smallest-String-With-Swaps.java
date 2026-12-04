/*
 * LeetCode 1202. Smallest String With Swaps (Medium)
 * https://leetcode.com/problems/smallest-string-with-swaps/
 *
 * QUESTION
 * You are given a string s and pairs of indices that can be swapped any
 * number of times. Return the lexicographically smallest string you can
 * get by swapping characters at those indices.
 *
 * HOW I SOLVED IT (workflow)
 * 1. Read the question and notice swaps connect indices, so indices linked
 *    by pairs (directly or through other indices) can freely exchange
 *    characters: this is a Union-Find shape.
 * 2. Union every pair, then group indices by their root; each group holds
 *    the positions whose characters can be permuted among themselves.
 * 3. For each group, collect its characters, sort them, sort the indices,
 *    and place the smallest characters at the smallest indices.
 * 4. Build the answer string from the placed characters and return it.
 * 5. Checked against the samples, then submitted.
 *
 * Pattern: Union-Find (Disjoint Set Union)
 * Time: O(n log n)  Space: O(n)
 */

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        for (List<Integer> p : pairs) {
            union(parent, p.get(0), p.get(1));
        }
        Map<Integer, List<Integer>> groups = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = find(parent, i);
            groups.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
        }
        char[] ans = new char[n];
        for (List<Integer> idx : groups.values()) {
            List<Character> chars = new ArrayList<>();
            for (int i : idx) chars.add(s.charAt(i));
            Collections.sort(chars);
            Collections.sort(idx);
            for (int i = 0; i < idx.size(); i++) ans[idx.get(i)] = chars.get(i);
        }
        return new String(ans);
    }
    private int find(int[] parent, int x) {
        if (parent[x] != x) parent[x] = find(parent, parent[x]);
        return parent[x];
    }
    private void union(int[] parent, int a, int b) {
        int ra = find(parent, a), rb = find(parent, b);
        if (ra != rb) parent[ra] = rb;
    }
}
