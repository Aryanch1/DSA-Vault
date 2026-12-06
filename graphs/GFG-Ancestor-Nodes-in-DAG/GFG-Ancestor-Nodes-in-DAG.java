/*
 * GFG. Ancestor Nodes in DAG (Medium)
 * https://www.geeksforgeeks.org/problems/ancestor-nodes-in-dag/1
 *
 * QUESTION
 * Given a directed acyclic graph (a graph of one way arrows with no
 * cycles) with nodes numbered 0 to n - 1, an ancestor of a node x is any
 * node y that can reach x by following the arrows. A node is not its own
 * ancestor. For every node, return the sorted list of all its ancestors.
 *
 * HOW I SOLVED IT (workflow)
 * 1. The graph arrives as an adjacency list (for each node, the list of nodes its arrows point to). Count, for each node, how many arrows point into
 *    it (its indegree).
 * 2. Process the nodes in topological order, which means an order where
 *    every node is handled only after all nodes with arrows into it.
 *    Kahn method does this with a queue, starting from indegree 0 nodes.
 * 3. Keep, for each node, a BitSet: a row of yes or no flags, one per
 *    node, marking which nodes are its ancestors.
 * 4. When a node u is processed, for each arrow u to v: mark u as an
 *    ancestor of v, and copy all of u ancestors into v ancestor set,
 *    because anything that can reach u can continue on to v.
 * 5. Lower v indegree by one; when it reaches 0, all of v ancestors are
 *    final, so v joins the queue.
 * 6. Read each BitSet from low to high; the marked positions are already
 *    in ascending order, which is the sorted list the problem asks for.
 * 7. Sample check: the chain 0 to 1 to 2 gives [[], [0], [0, 1]].
 *    All three samples pass, then the solution was submitted.
 *
 * Pattern: Topological Sort (Kahn), BitSet, Graph
 * Time: O(n * (n + m) / wordsize) in practice, within the expected O(n * (n + m))  Space: O(n * n) bits for the ancestor sets
 */
import java.util.*;
class Solution {
    public ArrayList<ArrayList<Integer>> findAncestors(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] indeg = new int[n];
        for (int u = 0; u < n; u++)
            for (int v : adj.get(u)) indeg[v]++;
        BitSet[] anc = new BitSet[n];
        for (int i = 0; i < n; i++) anc[i] = new BitSet(n);
        ArrayDeque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) if (indeg[i] == 0) q.add(i);
        while (!q.isEmpty()) {
            int u = q.poll();
            for (int v : adj.get(u)) {
                anc[v].set(u);
                anc[v].or(anc[u]);
                if (--indeg[v] == 0) q.add(v);
            }
        }
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            ArrayList<Integer> list = new ArrayList<>();
            for (int b = anc[i].nextSetBit(0); b >= 0; b = anc[i].nextSetBit(b + 1)) list.add(b);
            ans.add(list);
        }
        return ans;
    }
}
