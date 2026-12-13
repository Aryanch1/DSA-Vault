# Longest Cycle in Special Graph

Problem link: https://www.geeksforgeeks.org/problems/length-of-longest-cycle-in-a-graph/1

Difficulty: Hard
Problem Type: Graphs
Pattern: Graphs (peeling nodes with Kahn's algorithm, then counting cycles)
Time Complexity: O(V + E), where V is the number of nodes and E is the number of edges
Space Complexity: O(V) for the indegree counts, the queue, and the visited marks

## The question, in plain words

You are given a directed graph. A graph is a set of points, called nodes or vertices, connected by arrows, called edges. Directed means each arrow goes one way only, like a one way street.

This graph is special in one way: every node has at most one arrow leaving it. A node can have one outgoing arrow to exactly one other node, or it can have no outgoing arrow at all.

The graph is handed to you as an adjacency list. That is a list for every node telling you where its arrow points. If the list for a node is empty, that node has no outgoing arrow.

A cycle is a route that starts at a node, follows arrows, and eventually comes back to the same node it started from. The length of a cycle is how many nodes are on that loop. Your job is to find the length of the longest cycle in the whole graph. The graph may have several separate parts, and each part can hold at most one cycle because every node has only one outgoing arrow. If there is no cycle anywhere, return minus one.

## Watch the workflow

![Animated workflow showing the solution step by step on a sample](workflow.gif)

## Instructions, step by step

1. Count, for every node, how many arrows point into it. This count is called the indegree of the node.
2. Put every node whose indegree is zero into a queue, which is a line where items are taken out in the order they went in. A node with indegree zero can never sit on a cycle, because a cycle needs an arrow coming into every node on it.
3. Take nodes out of the queue one by one and mark them removed. When a node is removed, its outgoing arrow disappears too, so lower the indegree of the node it pointed to by one. If that count reaches zero, that node also joins the queue. This step peels away all the paths that only lead into a cycle without being part of it.
4. When the queue runs out, every node that was never removed must sit on a cycle. Nodes off a cycle always get peeled away eventually, and nodes on a cycle never do, because each one keeps an incoming arrow from the previous node on the same cycle.
5. Walk through the remaining nodes, following arrows and marking each node as visited, and count how many nodes are on each cycle.
6. Keep the biggest count you find. That is the answer. If no node remained after peeling, return minus one, because there is no cycle.

## Flowchart

```mermaid
flowchart TD
    A[Start with the adjacency list of the graph] --> B[Count how many arrows point into each node]
    B --> C[Put every node with zero incoming arrows into a queue]
    C --> D{Is the queue empty?}
    D -- No --> E[Remove the front node and mark it removed]
    E --> F[Lower the incoming count of the node it pointed to]
    F --> G{Did that count reach zero?}
    G -- Yes --> H[Add that node to the queue]
    G -- No --> D
    H --> D
    D -- Yes --> I[Walk each group of nodes that were never removed]
    I --> J[Count the nodes on each cycle and keep the largest count]
    J --> K{Was any cycle found?}
    K -- Yes --> L[Return the largest cycle length]
    K -- No --> M[Return minus one]
```

## The answer

Worked sample: the adjacency list is [[5], [0], [4], [1], [6], [6], [3]] and the expected output is 5.

Read the list node by node. Node 0 points to 5, node 1 points to 0, node 2 points to 4, node 3 points to 1, node 4 points to 6, node 5 points to 6, and node 6 points to 3.

First count incoming arrows. Node 2 is the only node nobody points to, so node 2 is peeled away first, and its arrow to node 4 disappears with it. After that, every remaining node still has an incoming arrow from another remaining node, so the peeling stops.

The remaining nodes are 0, 1, 3, 5 and 6. Follow them in order: 0 goes to 5, 5 goes to 6, 6 goes to 3, 3 goes to 1, and 1 goes back to 0. That closes one loop with 5 nodes on it. It is the only cycle, so the longest cycle length is 5, which matches the expected output.

The full accepted Java code (fitted to the editor skeleton shown on the problem page; the class name and function signature on the page rule the submitted file):

```java
import java.util.*;

class Solution {
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] indegree = new int[n];
        for (int i = 0; i < n; i++) {
            for (int v : adj.get(i)) {
                indegree[v]++;
            }
        }
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }
        boolean[] removed = new boolean[n];
        while (!queue.isEmpty()) {
            int u = queue.poll();
            removed[u] = true;
            for (int v : adj.get(u)) {
                indegree[v]--;
                if (indegree[v] == 0) {
                    queue.add(v);
                }
            }
        }
        boolean[] visited = new boolean[n];
        int answer = -1;
        for (int i = 0; i < n; i++) {
            if (removed[i] || visited[i]) {
                continue;
            }
            int current = i;
            int count = 0;
            while (!visited[current]) {
                visited[current] = true;
                count++;
                if (adj.get(current).isEmpty()) {
                    count = 0;
                    break;
                }
                current = adj.get(current).get(0);
            }
            if (count > 0) {
                answer = Math.max(answer, count);
            }
        }
        return answer;
    }
}
```

Code files in this folder:

- [Java solution](GFG-Longest-Cycle-in-Special-Graph.java)
