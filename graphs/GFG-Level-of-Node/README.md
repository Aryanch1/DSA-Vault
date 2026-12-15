# [GFG - Level of Node](https://www.geeksforgeeks.org/problems/level-of-nodes-1587115620/1)

- **Difficulty:** Medium
- **Problem Type:** Graphs
- **Pattern:** BFS
- **Time Complexity:** O(V + E)
- **Space Complexity:** O(V)

## The question, in plain words

You are given an undirected graph as an adjacency list and a node `x`. Starting from node `0`, find the level of node `x`, meaning the number of edges on the shortest path from `0` to `x`. If `x` cannot be reached, return `-1`.

## Watch the workflow

> 🎬 Workflow GIF: missing (workflow.gif is not available for this folder yet).

## Instructions, step by step

1. If `x` is outside the valid node range, return `-1` straight away.
2. Create a distance array filled with `-1`, meaning "not visited yet".
3. Put node `0` in a queue with distance `0`.
4. Take nodes out of the queue one by one. Because BFS explores level by level, the first time you reach a node is through the shortest path.
5. If the node you took out is `x`, return its distance.
6. For each neighbour that is still unvisited, set its distance to the current distance plus one and add it to the queue.
7. If the queue empties without reaching `x`, return its distance, which is still `-1`.

## Flowchart

```mermaid
flowchart TD
    A[Start BFS from node 0 with distance 0] --> B{Queue empty?}
    B -- Yes --> C[Return distance of x, which is -1 if unreached]
    B -- No --> D[Take front node u from queue]
    D --> E{u equals x?}
    E -- Yes --> F[Return distance of u]
    E -- No --> G[For each unvisited neighbour, set distance plus 1 and enqueue]
    G --> B
```

## The answer

Worked sample: `V = 8`, edges `[[0,1],[0,2],[1,3],[2,4],[2,7],[3,5],[3,6],[4,7]]`, `x = 7`. BFS from `0` reaches `1` and `2` at level 1, then `3`, `4` and `7` at level 2, so node `7` is at level `2`. Answer: `2`.

Code file in this folder: [Java](GFG-Level-of-Node.java)

```java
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
```
