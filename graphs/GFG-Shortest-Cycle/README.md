# Shortest Cycle

Problem link: https://www.geeksforgeeks.org/problems/shortest-cycle/1

Difficulty: Hard

Problem Type: Graphs

Pattern: Graphs (Breadth First Search)

Time Complexity: O(V * (V + E))

Space Complexity: O(V + E)

## The question, in plain words

You are given an undirected graph, which means a set of points called vertices joined by lines called edges, where each edge can be walked both ways. A cycle is a loop that starts and ends at the same vertex without reusing an edge. Find the length, meaning the number of edges, of the shortest such loop. If there is no loop, return -1 (minus one).

## Watch the workflow

![Animated workflow](workflow.gif)

## Instructions, step by step

1. Build neighbour lists: for each vertex, list every vertex joined to it by an edge.
2. Pick a starting vertex and run breadth first search, which means visiting vertices level by level, nearest first.
3. Record the distance (number of edges from the start) and the parent (the vertex we came from) for each vertex.
4. If we see an edge to an already visited vertex that is not the parent edge, that edge closes a cycle. Its length is distance to one end plus distance to the other end plus 1 for the closing edge.
5. Repeat the search from every vertex and keep the smallest cycle length found.
6. If no cycle was found, return -1; otherwise return the smallest length.

## Flowchart

```mermaid
flowchart TD
    A[Build neighbour lists from edges] --> B[Pick next start vertex]
    B --> C[Run breadth first search from start]
    C --> D{Edge to visited vertex that is not parent?}
    D -- Yes --> E[Compute cycle length and keep minimum]
    D -- No --> F{More vertices to visit?}
    E --> F
    F -- Yes --> C
    F -- No --> G{More start vertices?}
    G -- Yes --> B
    G -- No --> H[Return minimum or -1 if none]
```

## The answer

For the sample with V = 7 and edges [[0,5],[0,6],[5,1],[6,1],[6,2],[2,3],[3,4],[1,4]], one cycle is 0 to 5 to 1 to 6 to 0 with length 4, and another is length 5. The smallest is 4, so the answer is 4.

Full accepted Java code:

```java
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
```

Code file: [Java](GFG-Shortest-Cycle.java)
