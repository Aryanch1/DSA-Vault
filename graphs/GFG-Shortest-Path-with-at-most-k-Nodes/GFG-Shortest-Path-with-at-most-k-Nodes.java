/*
 * GFG. Shortest Path with at most k Nodes (Medium)
 * https://www.geeksforgeeks.org/problems/shortest-path-with-at-most-k-nodes/1
 *
 * QUESTION
 * Given a weighted directed graph (places joined by one way roads, each
 * road with a cost), a start place, a destination place, and a number k,
 * find the minimum cost to travel from start to destination using at most
 * k intermediate nodes (places between start and destination), which
 * means at most k + 1 roads. Return -1 when no such trip exists.
 *
 * HOW I SOLVED IT (workflow)
 * 1. Keep a distance list: cheapest known cost from the start to each
 *    place. Start is 0, every other place starts as not reached.
 * 2. Run exactly k + 1 rounds, because at most k intermediate nodes means
 *    at most k + 1 roads.
 * 3. Each round starts from a copy of the distance list, so one round adds
 *    exactly one more road to every trip.
 * 4. In a round, check every road once: if its start place was reached and
 *    this road reaches its end place more cheaply, update the copy.
 * 5. After k + 1 rounds, return the destination distance, or -1 if the
 *    destination was never reached.
 * 6. Sample check: the 6 node sample with k = 2 gives 60, and the 3 node
 *    sample with k = 1 gives 20. Both samples pass, then the solution
 *    was submitted.
 *
 * Pattern: Shortest Path, Limited Edge Bellman Ford
 * Time: O(k * E), where E is the number of edges
 * Space: O(V), where V is the number of vertices
 */
class Solution {
    public int findCheapestCost(int V, int[][] edges, int src, int dst, int k) {
        final int INF = Integer.MAX_VALUE / 2;
        int[] dist = new int[V];
        java.util.Arrays.fill(dist, INF);
        dist[src] = 0;
        int maxEdges = k + 1;
        for (int e = 0; e < maxEdges; e++) {
            int[] next = dist.clone();
            for (int[] edge : edges) {
                int u = edge[0], v = edge[1], w = edge[2];
                if (dist[u] != INF && dist[u] + w < next[v]) {
                    next[v] = dist[u] + w;
                }
            }
            dist = next;
        }
        return dist[dst] == INF ? -1 : dist[dst];
    }
}
