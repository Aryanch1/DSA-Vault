/*
 * GeeksforGeeks: Detect Cycle in a Directed Graph (Medium)
 * https://www.geeksforgeeks.org/problems/detect-cycle-in-a-directed-graph/1
 *
 * Kahn's topological sort: if the topo order covers every vertex there is
 * no cycle; a short order means the remaining vertices sit on a cycle.
 * Pattern: topological sort (Kahn, BFS on indegrees).
 * Time: O(V + E)  Space: O(V)
 */
import java.util.*;

class Solution {
    public boolean isCyclic(int V, ArrayList<ArrayList<Integer>> adj) {
        int[] indeg = new int[V];
        for (int u = 0; u < V; u++)
            for (int v : adj.get(u)) indeg[v]++;

        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < V; i++) if (indeg[i] == 0) q.add(i);

        int seen = 0;
        while (!q.isEmpty()) {
            int u = q.poll();
            seen++;
            for (int v : adj.get(u)) if (--indeg[v] == 0) q.add(v);
        }
        return seen != V;
    }
}
