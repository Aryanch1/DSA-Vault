/*
 * GFG - Minimum Height Roots
 * URL: https://www.geeksforgeeks.org/problems/minimum-height-roots/1
 *
 * QUESTION:
 * Given the adjacency list adj of a tree, return all vertices that give the
 * minimum possible height when used as the root of the tree. The height is
 * the longest distance from the root to any other node.
 *
 * HOW I SOLVED IT:
 * 1. The best roots are the middle nodes of the tree. A leaf (a node with only
 *    one connection) makes the far side of the tree very deep, so it is
 *    removed first.
 * 2. Count the connections (degree) of every node and put all leaves into a
 *    queue.
 * 3. Peel one layer at a time: remove the whole current layer of leaves, and
 *    any neighbor whose connection count drops to one becomes a new leaf.
 * 4. Keep peeling until at most two nodes remain. Those last nodes are the
 *    center of the tree, so they give the minimum height.
 * 5. If the tree has only one node, the answer is just that node.
 * 6. Sample check: adj = [[2], [2], [0, 1, 3], [2, 4], [3]] -> leaves 0, 1, 4
 *    are removed, nodes 2 and 3 remain -> answer [2, 3].
 * 7. Submitted on GeeksforGeeks in Java and accepted (235/235 test cases).
 *
 * Pattern: Leaf peeling (topological removal, layer by layer)
 * Time complexity: O(n)
 * Space complexity: O(n)
 */
import java.util.*;

class Solution {
    public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        ArrayList<Integer> res = new ArrayList<>();
        if (n == 1) { res.add(0); return res; }
        int[] degree = new int[n];
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            degree[i] = adj.get(i).size();
            if (degree[i] == 1) q.add(i);
        }
        int remaining = n;
        while (remaining > 2) {
            int sz = q.size();
            remaining -= sz;
            for (int i = 0; i < sz; i++) {
                int leaf = q.poll();
                for (int nb : adj.get(leaf)) {
                    if (--degree[nb] == 1) q.add(nb);
                }
            }
        }
        res.addAll(q);
        Collections.sort(res);
        return res;
    }
}
