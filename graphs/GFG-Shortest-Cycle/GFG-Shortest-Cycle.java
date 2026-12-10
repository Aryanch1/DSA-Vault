/*
 * Problem: Shortest Cycle
 * URL: https://www.geeksforgeeks.org/problems/shortest-cycle/1
 *
 * QUESTION
 * Given an undirected graph with V vertices and edges, find the length of the
 * shortest cycle (a loop that returns to its start). Return -1 if there is none.
 *
 * HOW I SOLVED IT
 * 1. Build neighbour lists from the edge list.
 * 2. Run breadth first search (level by level search) from every vertex.
 * 3. Track distance and parent for each visited vertex.
 * 4. When an edge joins two visited vertices that are not parent and child,
 *    it closes a cycle; its length is dist[u] + dist[v] + 1.
 * 5. Keep the minimum length found.
 * 6. Sample check: the sample graph gives 4. Submitted.
 *
 * Pattern: Graphs (Breadth First Search)
 * Time Complexity: O(V * (V + E))
 * Space Complexity: O(V + E)
 */

import java.util.*;

class Solution {
    public int shortCycle(int V, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        int ans = Integer.MAX_VALUE;
        for (int s = 0; s < V; s++) {
            int[] dist = new int[V];
            Arrays.fill(dist, -1);
            int[] parent = new int[V];
            Arrays.fill(parent, -1);
            Queue<Integer> q = new ArrayDeque<>();
            q.add(s);
            dist[s] = 0;
            while (!q.isEmpty()) {
                int u = q.poll();
                for (int v : adj.get(u)) {
                    if (dist[v] == -1) {
                        dist[v] = dist[u] + 1;
                        parent[v] = u;
                        q.add(v);
                    } else if (parent[u] != v && parent[v] != u) {
                        ans = Math.min(ans, dist[u] + dist[v] + 1);
                    }
                }
            }
        }
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}
