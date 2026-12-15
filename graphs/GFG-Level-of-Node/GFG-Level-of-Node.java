/*
 * GFG - Level of Node
 * https://www.geeksforgeeks.org/problems/level-of-nodes-1587115620/1
 *
 * QUESTION
 * Given an undirected graph as an adjacency list and a node x, find the
 * level of x from node 0, meaning the number of edges on the shortest
 * path from 0 to x. Return -1 if x cannot be reached.
 *
 * HOW I SOLVED IT
 * 1. If x is outside the valid node range, return -1.
 * 2. Fill a distance array with -1 (unvisited) and queue node 0 at
 *    distance 0.
 * 3. BFS explores level by level, so the first time a node is reached
 *    is through the shortest path.
 * 4. When the node taken from the queue is x, return its distance.
 * 5. For each unvisited neighbour, set distance + 1 and enqueue it.
 * 6. If the queue empties, x was never reached, so return -1.
 * 7. Checked the samples with Run (outputs 2 and -1), then submitted:
 *    Problem Solved Successfully.
 *
 * Pattern: BFS
 * Time Complexity: O(V + E)
 * Space Complexity: O(V)
 */
class Solution {
    public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
        int V = adj.size();
        if (x < 0 || x >= V) return -1;
        int[] dist = new int[V];
        java.util.Arrays.fill(dist, -1);
        java.util.Queue<Integer> q = new java.util.ArrayDeque<>();
        dist[0] = 0; q.add(0);
        while (!q.isEmpty()) {
            int u = q.poll();
            if (u == x) return dist[u];
            for (int v : adj.get(u)) {
                if (dist[v] == -1) { dist[v] = dist[u] + 1; q.add(v); }
            }
        }
        return dist[x];
    }
}
