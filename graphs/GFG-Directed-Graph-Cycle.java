/*
 * GeeksforGeeks: Detect Cycle in a Directed Graph (Medium)
 * https://www.geeksforgeeks.org/problems/detect-cycle-in-a-directed-graph/1
 *
 * QUESTION
 * Given a directed graph with V vertices and its adjacency list, return
 * true if the graph contains a cycle, otherwise false.
 *
 * HOW I SOLVED IT (workflow)
 * 1. A directed graph has a cycle exactly when it has no topological
 *    order, so I turned the question into: can I order every vertex?
 * 2. Count the indegree of every vertex.
 * 3. Queue all zero indegree vertices; repeatedly remove one, count it,
 *    and lower the indegree of its neighbors, queueing any that reach 0.
 * 4. Vertices on a cycle never reach indegree 0, so if the removed count
 *    is less than V, the leftovers sit on a cycle: return true.
 * 5. Checked against the samples, then submitted.
 *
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
