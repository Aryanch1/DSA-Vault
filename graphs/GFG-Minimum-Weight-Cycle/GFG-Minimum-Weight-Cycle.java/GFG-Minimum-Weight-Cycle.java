/*
 * GFG. Minimum Weight Cycle (Hard)
 * https://www.geeksforgeeks.org/problems/minimum-weight-cycle/1
 *
 * QUESTION
 * Given an undirected weighted graph, find the weight of the minimum
 * weight cycle in the graph. The graph is guaranteed to contain at
 * least one cycle.
 *
 * HOW I SOLVED IT (workflow)
 * 1. Read the question and notice that every cycle contains some edge,
 *    so the lightest cycle must be the lightest cycle through one of
 *    the edges.
 * 2. Take each edge (u, v) with weight w in turn, and pretend that edge
 *    does not exist. The cheapest route from u to v using the other
 *    edges, plus the removed edge, is a cycle through that edge.
 * 3. Run Dijkstra's algorithm from u to v, skipping the removed edge in
 *    both directions, to get that cheapest route.
 * 4. Add w to the cheapest route's cost. That is the best cycle weight
 *    that uses this edge.
 * 5. Keep the smallest cycle weight over all edges and return it.
 * 6. Checked against the samples (242/242 test cases passed), then
 *    submitted.
 *
 * Pattern: Dijkstra's algorithm, minimum weight cycle by removing each edge.
 * Time: O(E * (E log V))  Space: O(V + E)
 */
class Solution {
    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int n = adj.size();
        int ans = Integer.MAX_VALUE;
        for (int u = 0; u < n; u++) {
            for (ArrayList<Integer> e : adj.get(u)) {
                int v = e.get(0);
                int w = e.get(1);
                if (u < v) {
                    int d = shortestPath(adj, u, v);
                    if (d != Integer.MAX_VALUE) {
                        ans = Math.min(ans, d + w);
                    }
                }
            }
        }
        return ans;
    }

    private int shortestPath(ArrayList<ArrayList<ArrayList<Integer>>> adj, int src, int dst) {
        int n = adj.size();
        int[] dist = new int[n];
        java.util.Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        java.util.PriorityQueue<int[]> pq = new java.util.PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.offer(new int[]{0, src});
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int d = cur[0], u = cur[1];
            if (d != dist[u]) continue;
            if (u == dst) return d;
            for (ArrayList<Integer> e : adj.get(u)) {
                int v = e.get(0);
                int w = e.get(1);
                if (u == src && v == dst) continue;
                if (u == dst && v == src) continue;
                if (dist[v] > d + w) {
                    dist[v] = d + w;
                    pq.offer(new int[]{dist[v], v});
                }
            }
        }
        return dist[dst];
    }
}
