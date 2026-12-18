# GeeksforGeeks. Shortest Path from Source to Destination

Problem link: https://www.geeksforgeeks.org/problems/shortest-path-in-weighted-undirected-graph/1

Difficulty: Medium
Problem Type: Graphs
Pattern: Dijkstra from both ends, then smallest-next-step walk
Time Complexity: O((V + E) log V)
Space Complexity: O(V)

## The question, in plain words

You are given a map of places numbered 1 to V. Roads connect places in both directions, and each road has a positive weight, meaning a travel cost. The map is given as an adjacency list, which simply means: for each place, a list of its neighbours, each written as [neighbour, weight]. Given a start place src and a target place dest, return the route with the smallest total weight. If two routes tie on weight, return the lexicographically smallest route, meaning the one whose place numbers are smaller at the first position where the routes differ, like dictionary order. If no route exists, return [-1].

## Watch the workflow

![Animated workflow](workflow.gif)

## Instructions, step by step

1. Goal in plain words: find the cheapest route from src to dest, and if several routes cost the same, pick the one with the smaller place numbers first.
2. Use Dijkstra's method, which finds the cheapest travel cost from one place to every other place. It works like ripples: always expand the cheapest place reached so far, because all road weights are positive, so the first time a place is settled its cost cannot improve.
3. Run it twice: once from src, giving the cheapest cost to reach each place from the start, and once from dest, giving the cheapest cost from each place to the target. Roads go both ways, so the same map works for both runs.
4. If dest was never reached from src, there is no route, so return [-1].
5. Now build the answer one place at a time. From the current place, a neighbour can be the next step only if stepping there keeps us on a cheapest route: cost from src to here, plus this road, plus cost from neighbour to dest must equal the cheapest total.
6. Among all neighbours that pass that test, pick the smallest place number. Why this gives the dictionary-smallest route: the routes first differ at this next position, so the smallest possible next number wins, and the test guarantees a cheapest finish still exists from there.
7. Repeat until dest is reached. Each step moves to a place with a strictly larger cost from src, so we never loop back and always finish.
8. Sample check: src 1, dest 6, with routes 1-2-4-6 and 1-3-4-6 both costing 3. At place 1 both 2 and 3 keep a cheapest route, so pick 2, then 4, then 6. Answer [1, 2, 4, 6], matching the sample. Submitted on GeeksforGeeks in Java.

## Flowchart

```mermaid
flowchart TD
    A[Start at src] --> B[Cheapest costs from src to everywhere]
    B --> C[Cheapest costs from dest to everywhere]
    C --> D{Is dest reachable from src?}
    D -->|No| E[Return -1: no route]
    D -->|Yes| F[Look at neighbours of current place]
    F --> G[Keep neighbours that stay on a cheapest route]
    G --> H[Pick the smallest such place number]
    H --> I{Reached dest?}
    I -->|No| F
    I -->|Yes| J[Return the route built step by step]
```

## The answer

For the sample with src 1 and dest 6: routes 1-2-4-6 and 1-3-4-6 both cost 3, the cheapest possible. At place 1, both neighbours 2 and 3 can still finish at total cost 3, so pick the smaller number 2. From 2 the only cheapest continuation is 4, then 6. The answer is [1, 2, 4, 6].

```java
class Solution {
    public ArrayList<Integer> shortestPath(ArrayList<ArrayList<ArrayList<Integer>>> adj,
                                           int src, int dest) {
        long[] distSrc = dijkstra(adj, src);
        long[] distDest = dijkstra(adj, dest);
        ArrayList<Integer> ans = new ArrayList<>();
        if (distSrc[dest] == Long.MAX_VALUE) {
            ans.add(-1);
            return ans;
        }
        int u = src;
        ans.add(u);
        while (u != dest) {
            int best = Integer.MAX_VALUE;
            for (ArrayList<Integer> e : adj.get(u - 1)) {
                int v = e.get(0);
                long w = e.get(1);
                if (distSrc[u] + w == distSrc[v] && distSrc[u] + w + distDest[v] == distSrc[dest]) {
                    best = Math.min(best, v);
                }
            }
            u = best;
            ans.add(u);
        }
        return ans;
    }

    private long[] dijkstra(ArrayList<ArrayList<ArrayList<Integer>>> adj, int s) {
        int V = adj.size();
        long[] dist = new long[V + 1];
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[s] = 0;
        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(a -> a[0]));
        pq.offer(new long[]{0, s});
        while (!pq.isEmpty()) {
            long[] cur = pq.poll();
            long du = cur[0];
            int u = (int) cur[1];
            if (du != dist[u]) continue;
            for (ArrayList<Integer> e : adj.get(u - 1)) {
                int v = e.get(0);
                long nd = du + e.get(1);
                if (nd < dist[v]) {
                    dist[v] = nd;
                    pq.offer(new long[]{nd, v});
                }
            }
        }
        return dist;
    }
}
```

Code files in this folder:
- [Java solution](GFG-Shortest-Path-from-Source-to-Destination.java)
