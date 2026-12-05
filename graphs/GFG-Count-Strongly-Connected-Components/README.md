# GeeksforGeeks. Count Strongly Connected Components

https://www.geeksforgeeks.org/problems/strongly-connected-components-kosarajus-algo/1

Difficulty: Medium

Problem Type: Graphs

Pattern: Kosaraju, Depth First Search, Reversed Graph

Time Complexity: O(V + E), where V is the number of vertices and E is the number of edges

Space Complexity: O(V + E), for the reversed graph and the visit marks

## The question, in plain words

You are given a directed graph, which means a set of points called vertices joined by one way arrows called edges. A strongly connected component is a group of vertices where, starting from any vertex in the group, you can follow arrows and reach every other vertex in the same group, and come back the same way. Count how many separate groups like this the graph contains, and return that count.

## Watch the workflow

![Animated workflow](workflow.gif)

## Instructions, step by step

1. Note the number of vertices, called V. Create a mark for each vertex saying it has not been visited yet, and an empty list for the finishing order.
2. First walk: starting from each unvisited vertex, walk along the arrows as deep as you can, which is called depth first search. When a vertex has no unvisited neighbour left, add it to the finishing order list.
3. Build the reversed graph: copy every arrow but point it the opposite way.
4. Clear all the visit marks.
5. Second walk: read the finishing order list from last to first. Each time you meet a vertex that is still unvisited, you have found one new strongly connected component, so add 1 to the count.
6. From that vertex, walk on the reversed graph and mark every vertex you can reach. Those vertices all belong to the same component.
7. When the whole finishing order has been read, the count is the answer.

## Flowchart

```mermaid
flowchart TD
    A[START] --> B[Walk the graph depth first and record the order vertices finish]
    B --> C[Build a second graph with every arrow reversed]
    C --> D[Read the finishing order from last to first]
    D --> E{Is this vertex still unvisited?}
    E -->|YES| F[Add 1 to the component count and walk the reversed graph marking every reachable vertex]
    E -->|NO| G[Skip it, it already belongs to a counted component]
    F --> H{Are there more vertices in the finishing order?}
    G --> H
    H -->|YES| D
    H -->|NO| I[Return the component count]
```

## The answer

Answer for the sample: 3. For the graph with arrows 0 to 1, 1 to 2, 2 to 0 and 3, 3 to 4, 4 to 3 and 5, and 4 to 5, the groups are {0, 1, 2}, {3, 4} and {5}. Every vertex inside a group can reach every other vertex in that group, and no vertex can complete a round trip to a vertex outside its group, so the total number of strongly connected components is 3.

The full accepted solution:

```java
import java.util.*;
class Solution {
    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        boolean[] vis = new boolean[V];
        ArrayList<Integer> order = new ArrayList<>();
        for (int i = 0; i < V; i++) if (!vis[i]) {
            ArrayDeque<int[]> stack = new ArrayDeque<>();
            stack.push(new int[]{i, 0}); vis[i] = true;
            while (!stack.isEmpty()) {
                int[] cur = stack.peek(); int node = cur[0];
                if (cur[1] < adj.get(node).size()) {
                    int nb = adj.get(node).get(cur[1]++);
                    if (!vis[nb]) { vis[nb] = true; stack.push(new int[]{nb, 0}); }
                } else { order.add(node); stack.pop(); }
            }
        }
        ArrayList<ArrayList<Integer>> rev = new ArrayList<>();
        for (int i = 0; i < V; i++) rev.add(new ArrayList<>());
        for (int u = 0; u < V; u++) for (int v : adj.get(u)) rev.get(v).add(u);
        Arrays.fill(vis, false); int cnt = 0;
        for (int i = order.size() - 1; i >= 0; i--) {
            int src = order.get(i); if (vis[src]) continue; cnt++;
            ArrayDeque<Integer> st = new ArrayDeque<>(); st.push(src); vis[src] = true;
            while (!st.isEmpty()) { int node = st.pop(); for (int nb : rev.get(node)) if (!vis[nb]) { vis[nb] = true; st.push(nb); } }
        }
        return cnt;
    }
}
```

Code files: [Java](GFG-Count-Strongly-Connected-Components.java)
