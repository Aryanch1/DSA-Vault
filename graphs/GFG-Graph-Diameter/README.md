# Graph Diameter

Problem link: https://www.geeksforgeeks.org/problems/graph-diameter/1

Difficulty: Medium

Problem Type: Graphs

Pattern: Graphs (Breadth First Search)

Time Complexity: O(V + E)

Space Complexity: O(V + E)

## The question, in plain words

You are given a connected graph (a set of points called vertices, joined by lines called edges) that has no cycles, so it is a tree. The vertices are numbered 0 to V - 1 and the edges are given as pairs of vertices. Find the diameter of the graph: the largest number of edges on any path (a route that follows edges) between two vertices.

## Watch the workflow

![Animated workflow](workflow.gif)

## Instructions, step by step

1. Build a neighbour list for every vertex from the edge list, so you can quickly see which vertices each vertex connects to.
2. Start a breadth first search (a level by level search that visits nearest vertices first) from vertex 0, recording the distance (number of edges) to every vertex.
3. The vertex with the largest distance is one end of the longest path. This is a known fact for trees: starting anywhere, the farthest vertex is always an end of the diameter.
4. Start a second breadth first search from that farthest vertex, again recording distances.
5. The largest distance in this second search is the length of the longest path, so return it as the diameter.

## Flowchart

```mermaid
flowchart TD
    A[Start with V vertices and the edge list] --> B[Build neighbour lists]
    B --> C[Breadth first search from vertex 0]
    C --> D[Find the farthest vertex from 0]
    D --> E[Breadth first search from that farthest vertex]
    E --> F[Find the largest distance in this search]
    F --> G[Return that distance as the diameter]
```

## The answer

For the sample V = 6 and edges = [[0, 1], [0, 4], [1, 3], [1, 2], [2, 5]], a breadth first search from vertex 0 reaches vertex 5 farthest away, at distance 3. A second search from vertex 5 reaches vertex 4 at distance 4, along the path 5 to 2 to 1 to 0 to 4. So the diameter is 4.

Full accepted Java code:

```java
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
```

Code files: [Java](GFG-Graph-Diameter.java)
