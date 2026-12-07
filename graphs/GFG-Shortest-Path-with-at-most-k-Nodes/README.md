# GFG. Shortest Path with at most k Nodes

https://www.geeksforgeeks.org/problems/shortest-path-with-at-most-k-nodes/1

Difficulty: Medium

Problem Type: Graphs

Pattern: Shortest Path, Limited Edge Bellman Ford (relax every road a fixed number of rounds)

Time Complexity: O(k × E), where E is the number of edges (roads) and k is the allowed number of intermediate nodes, because each round relaxes every edge once and there are k + 1 rounds

Space Complexity: O(V), where V is the number of vertices, for the distance list

## The question, in plain words

You are given a directed graph, which means a set of places (called vertices or nodes) joined by one way roads. Each road has a cost. You are also given a starting place, a destination place, and a number k. You must travel from the start to the destination using at most k intermediate nodes, which means at most k places between the start and the destination, so at most k + 1 roads in total. Return the smallest total cost of such a trip, or -1 (minus one, the signal for impossible) when no trip within the limit exists.

## Watch the workflow

![Animated workflow](workflow.gif)

## Instructions, step by step

1. Keep a distance list: for every place, the cheapest cost known so far to reach it from the start. Begin with the start at cost 0 and every other place at infinity, which here means "not reached yet" and is written in the code as a very large number.
2. Remember that at most k intermediate nodes means at most k + 1 roads, so the whole search runs for exactly k + 1 rounds, no more.
3. In each round, first take a copy of the distance list. The copy is important: working from the copy guarantees that one round adds exactly one more road to every trip, so the round count truly counts the roads used.
4. In the round, look at every road once. If the place the road starts from has been reached, check whether going through this road reaches its end place more cheaply than the copy currently says. If yes, update the copy. This check is called relaxing the road.
5. After all roads are checked, the copy becomes the new distance list, and the next round begins.
6. After k + 1 rounds, read the distance of the destination. If it is still the very large "not reached" number, no trip within the limit exists, so return -1. Otherwise return that distance, which is the cheapest cost using at most k intermediate nodes.

## Flowchart

```mermaid
flowchart TD
    A[START] --> B[Set the start distance to 0 and every other distance to not reached]
    B --> C[Begin a round: copy the distance list]
    C --> D[For each road, if its start was reached and this road is cheaper, update the copy]
    D --> E[Make the copy the new distance list]
    E --> F{Have k + 1 rounds run?}
    F -->|NO| C
    F -->|YES| G{Is the destination reached?}
    G -->|YES| H[Return its distance, the cheapest allowed cost]
    G -->|NO| I[Return -1 because no allowed trip exists]
```

## The answer

Answer for the sample: V = 3, roads [0 to 1 cost 10], [0 to 2 cost 50], [1 to 2 cost 10], start 0, destination 2, k = 1. The direct road 0 to 2 costs 50 and uses no intermediate node. The trip 0 to 1 to 2 costs 10 + 10 = 20 and uses exactly one intermediate node (node 1), which the limit allows. The cheaper allowed answer is 20.

The full accepted solution:

```java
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
```

Code files: [Java](GFG-Shortest-Path-with-at-most-k-Nodes.java)
