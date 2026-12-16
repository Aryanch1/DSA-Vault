# Euler Circuit and Path

Problem link: https://www.geeksforgeeks.org/problems/euler-circuit-and-path/1

Difficulty: Medium

Problem Type: Graphs

Pattern: Odd degree count plus connectivity check (Euler theorem)

Time O(V+E), Space O(V)

## The question, in plain words

A graph is a set of points (called vertices) joined by lines (called edges). You are given the graph as an adjacency list: for each point, a list of the points it is directly connected to. The question is whether you can take a walk that uses every edge exactly once, never lifting your pen and never reusing an edge. If such a walk exists and also ends back where it started, it is called an Euler circuit, and the answer is 2. If such a walk exists but ends somewhere different from the start, it is an Euler path, and the answer is 1. If no such walk exists, the answer is 0.

## Watch the workflow

workflow.gif pending — a step-by-step animation will be added here later.

## Instructions, step by step

1. Count the degree of each vertex. The degree is simply how many edges touch that point. A self-loop (an edge from a point back to itself) counts twice, because it uses up two edge-ends at that point. Why: the answer depends on whether these counts are odd or even.
2. Count how many vertices have an odd degree. Why: Euler's theorem says a walk using every edge exactly once can only start and end at odd-degree points, so there can be at most two of them.
3. If there are no edges at all, return 2 (an empty walk trivially starts and ends at the same place).
4. Check that all points with edges belong to one connected piece. Start at any point with an edge and walk along edges (this visiting process is called DFS, depth-first search) marking every point you can reach. Why: if the edges are split into separate islands, one walk can never cover them all.
5. If some point with edges was not reached, return 0.
6. If the odd-degree count is 0, every point is even, so the walk can return to its start: return 2.
7. If the odd-degree count is exactly 2, the walk starts at one odd point and ends at the other: return 1.
8. Otherwise return 0.

## Flowchart

```mermaid
flowchart TD
    A[Read adjacency list] --> B[Count degree of each vertex]
    B --> C[Count vertices with odd degree]
    C --> D{Any edges?}
    D -- No --> E[Return 2]
    D -- Yes --> F[DFS from a vertex with an edge]
    F --> G{All edge vertices reached?}
    G -- No --> H[Return 0]
    G -- Yes --> I{Odd degree count}
    I -- 0 --> J[Return 2 circuit]
    I -- 2 --> K[Return 1 path]
    I -- Other --> H
```

## The answer

Worked sample: triangle [[1,2],[0,2],[0,1]] -> 2. Each of the three vertices touches two edges, so every degree is 2, which is even, and the odd count is 0. The graph is connected (you can reach every point from point 0). So an Euler circuit exists: for example 0-1-2-0 uses every edge exactly once and returns to the start. The answer is 2.

Full Java code as submitted (live skeleton signature: isEulerCircuit(ArrayList<ArrayList<Integer>> adj)):

```java
import java.util.*;
class Solution {
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int start = -1;
        int odd = 0;
        for (int i = 0; i < n; i++) {
            int deg = 0;
            for (int v : adj.get(i)) deg += (v == i) ? 2 : 1;
            if (deg > 0 && start == -1) start = i;
            if ((deg & 1) == 1) odd++;
        }
        if (start == -1) return 2;
        boolean[] vis = new boolean[n];
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        stack.push(start);
        vis[start] = true;
        while (!stack.isEmpty()) {
            int u = stack.pop();
            for (int v : adj.get(u)) {
                if (!vis[v]) { vis[v] = true; stack.push(v); }
            }
        }
        for (int i = 0; i < n; i++) {
            if (!adj.get(i).isEmpty() && !vis[i]) return 0;
        }
        if (odd == 0) return 2;
        if (odd == 2) return 1;
        return 0;
    }
}
```

Code file:

- [Java solution](GFG-Euler-Circuit-and-Path.java)
