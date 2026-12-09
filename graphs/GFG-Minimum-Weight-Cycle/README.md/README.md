# GFG. Minimum Weight Cycle

https://www.geeksforgeeks.org/problems/minimum-weight-cycle/1

Difficulty: Hard

Problem Type: Graphs

Pattern: Dijkstra's Algorithm, Minimum Weight Cycle by Removing Each Edge

Time Complexity: O(E * (E log V)), where V is the number of vertices and E is the number of edges, because Dijkstra's algorithm is run once for every edge

Space Complexity: O(V + E), for the adjacency list and the distance array

## The question, in plain words

You are given an undirected graph where every connection (edge) has a weight, a cost to travel along it. Find the cycle - a route that starts at a place, visits other places, and comes back to where it started without reusing a connection - whose total weight is the smallest. The graph is guaranteed to contain at least one cycle.

## Watch the workflow

No workflow GIF was recorded for this solution.

## Instructions, step by step

1. Look at every edge of the graph, one at a time. Each edge joins two places, u and v, with weight w.
2. Pretend that edge does not exist, and find the cheapest route from u to v using only the other edges. That route, together with the edge you removed, forms a cycle.
3. Run Dijkstra's algorithm from u to find that cheapest route, skipping the removed edge in both directions.
4. Add the removed edge's weight w to the cheapest route's cost. That is the weight of the best cycle that uses this edge.
5. Keep the smallest cycle weight seen over all edges. That smallest value is the answer.
6. Return the smallest cycle weight.

## Flowchart

```mermaid
flowchart TD
    A[START] --> B[Read every edge u - v with weight w]
    B --> C[For each edge, run Dijkstra from u to v without that edge]
    C --> D[Cycle weight = shortest path + w]
    D --> E[Keep the smallest cycle weight]
    E --> F{More edges?}
    F -->|YES| C
    F -->|NO| G[Return the smallest cycle weight]
```

## The answer

Answer for the sample: the cycle 0 -> 1 -> 4 -> 0 has weight 2 + 1 + 3 = 6, and no cycle in the graph is lighter, so the answer is 6.

The full accepted solution:

```java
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
```

Code files: [Java](GFG-Minimum-Weight-Cycle.java)
