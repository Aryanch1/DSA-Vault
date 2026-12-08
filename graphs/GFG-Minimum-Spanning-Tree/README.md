# GFG. Minimum Spanning Tree

https://www.geeksforgeeks.org/problems/minimum-spanning-tree/1

Difficulty: Medium

Problem Type: Graphs

Pattern: Prim's Algorithm, Minimum Spanning Tree with a Priority Queue (always grow the tree by its cheapest connecting edge)

Time Complexity: O(E log V), where V is the number of vertices (places) and E is the number of edges (connections), because each edge can enter the priority queue once and each removal from the queue costs log V

Space Complexity: O(V + E), where V is the number of vertices and E is the number of edges, for the visited list and the priority queue

## The question, in plain words

You are given a graph, which means a set of places called vertices joined by connections called edges. Every edge has a weight, which is its cost. The graph is undirected, which means every connection works both ways, and connected, which means every place can be reached from every other place. A spanning tree is a set of edges that connects every vertex, uses the smallest number of edges possible, and contains no cycles (no loops back to a place already connected). The Minimum Spanning Tree is the spanning tree whose total weight is the smallest possible. Return that total weight.

## Watch the workflow

![Animated workflow](workflow.gif)

## Instructions, step by step

1. Use Prim's algorithm, which grows one tree step by step, always adding the cheapest edge that connects a new vertex to the tree.
2. Keep a visited list that marks which vertices are already inside the growing tree. At the start no vertex is visited.
3. Keep a priority queue, which is a container that always hands back the smallest item first. Put in a starting entry for vertex 0 with weight 0, because starting the tree costs nothing.
4. Repeatedly take the smallest entry out of the queue. If its vertex is already visited, throw it away and take the next one, because that vertex is already in the tree.
5. Otherwise mark the vertex visited and add the entry's weight to the running total. This weight is the cheapest cost of connecting this vertex to the tree.
6. Look at every edge leaving this newly added vertex. For each edge that leads to a vertex not yet visited, put that neighbour and the edge weight into the queue as a new candidate.
7. Keep going until the queue is empty, which means every vertex has been visited. The running total is the weight of the Minimum Spanning Tree, so return it.

## Flowchart

```mermaid
flowchart TD
    A[START] --> B[Put vertex 0 in the priority queue with weight 0 and mark nothing visited]
    B --> C[Take the cheapest entry out of the queue]
    C --> D{Is its vertex already visited?}
    D -->|YES| C
    D -->|NO| E[Mark the vertex visited and add its weight to the total]
    E --> F[Add every edge from this vertex to an unvisited neighbour into the queue]
    F --> G{Is the queue empty?}
    G -->|NO| C
    G -->|YES| H[Return the total, the Minimum Spanning Tree weight]
```

## The answer

Answer for the sample: the graph has vertices 0, 1 and 2, with edges 0 to 1 costing 5, 0 to 2 costing 1, and 1 to 2 costing 3. The cheapest way to connect all three vertices is the edge 0 to 2 costing 1 plus the edge 1 to 2 costing 3, for a total of 1 + 3 = 4. The edge costing 5 is left out because using it would only raise the total.

The full accepted solution:

```java
import java.util.*;

class Solution {
    static int spanningTree(int V, ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        boolean[] visited = new boolean[V];
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.add(new int[]{0, 0});
        int sum = 0;
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int w = cur[0];
            int u = cur[1];
            if (visited[u]) continue;
            visited[u] = true;
            sum += w;
            for (ArrayList<Integer> edge : adj.get(u)) {
                int v = edge.get(0);
                int wt = edge.get(1);
                if (!visited[v]) {
                    pq.add(new int[]{wt, v});
                }
            }
        }
        return sum;
    }
}
```

Code files: [Java](GFG-Minimum-Spanning-Tree.java)
