/*
 * Problem: Graph Diameter
 * URL: https://www.geeksforgeeks.org/problems/graph-diameter/1
 *
 * QUESTION
 * Given an undirected connected graph with no cycles (a tree) with V vertices
 * and an edge list, find the diameter: the number of edges in the longest
 * path between any two vertices in the graph.
 *
 * HOW I SOLVED IT
 * 1. Build neighbour lists (adjacency lists) from the edge list.
 * 2. Run breadth first search (level by level search) from vertex 0 and find
 *    the farthest vertex from it. In a tree this farthest vertex is always
 *    one end of the longest path.
 * 3. Run breadth first search again from that farthest vertex and find the
 *    largest distance reached.
 * 4. That largest distance is the diameter, so return it.
 * 5. Sample check: the first sample graph gives 4. Submitted.
 *
 * Pattern: Graphs (Breadth First Search)
 * Time Complexity: O(V + E)
 * Space Complexity: O(V + E)
 */

import java.util.*;

class Solution {
    public int diameter(int V, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        int[] first = bfs(0, adj);
        int[] second = bfs(first[0], adj);
        return second[1];
    }

    private int[] bfs(int start, List<List<Integer>> adj) {
        int n = adj.size();
        int[] dist = new int[n];
        Arrays.fill(dist, -1);
        Queue<Integer> q = new ArrayDeque<>();
        q.add(start);
        dist[start] = 0;
        int farNode = start;
        while (!q.isEmpty()) {
            int u = q.poll();
            farNode = u;
            for (int v : adj.get(u)) {
                if (dist[v] == -1) {
                    dist[v] = dist[u] + 1;
                    q.add(v);
                }
            }
        }
        return new int[]{farNode, dist[farNode]};
    }
}
