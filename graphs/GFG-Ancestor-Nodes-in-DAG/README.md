# GFG. Ancestor Nodes in DAG

https://www.geeksforgeeks.org/problems/ancestor-nodes-in-dag/1

Difficulty: Medium

Problem Type: Graphs

Pattern: Topological Sort (Kahn), BitSet, Graph

Time Complexity: O(n * (n + m)), as the problem expects, where n is the number of nodes and m is the number of edges; the BitSet copy makes each step much faster in practice

Space Complexity: O(n * n) bits, one ancestor flag row per node

## The question, in plain words

You are given a directed acyclic graph, which means a set of points joined by one way arrows, with no way to loop back to where you started. The points are called nodes and are numbered from 0 to V minus 1, and the graph is given as an adjacency list: for each node, the list of nodes its arrows point to. An ancestor of a node x is any other node y that can reach x by following the arrows in their direction. A node does not count as its own ancestor. For every node, return the list of all its ancestors, sorted from smallest to largest.

## Watch the workflow

![Animated workflow](workflow.gif)

## Instructions, step by step

1. The graph arrives as an adjacency list, which means for each node a list of the nodes its arrows point to. Read it as the arrows of the graph.
2. Count the indegree of each node, which means how many arrows point into it.
3. Put every node with indegree 0 in a queue. These nodes have no ancestors waiting to be processed, so they can go first. Processing nodes only after everything that points into them is called topological order.
4. Give every node a BitSet, which is a row of yes or no flags, one flag per node. A raised flag at position y in node x row means y is an ancestor of x.
5. Take a node u from the front of the queue. For each arrow from u to a node v, raise the flag for u in v row, and copy every raised flag from u row into v row. This is correct because anything that can reach u can travel one more arrow and reach v.
6. After passing u ancestors on, lower v indegree by one. When v indegree reaches 0, every node that points into v has been processed, so v ancestor row is complete and v joins the queue.
7. When the queue empties, read each node row from position 0 upward. The raised positions, in that order, are exactly its ancestors sorted in ascending order.

## Flowchart

```mermaid
flowchart TD
    A[START] --> B[Read the adjacency list and count indegree of every node]
    B --> C[Queue every node with indegree 0, give every node an empty ancestor BitSet]
    C --> D[Take the front node u from the queue]
    D --> E[For each arrow u to v: mark u as an ancestor of v and copy all ancestors of u into v]
    E --> F[Lower the indegree of v by 1]
    F --> G{Did the indegree of v reach 0?}
    G -->|YES| H[Add v to the queue, its ancestor set is final]
    G -->|NO| I{Are there more arrows from u?}
    H --> I
    I -->|YES| E
    I -->|NO| J{Is the queue empty?}
    J -->|NO| D
    J -->|YES| K[Read each BitSet in ascending order and return the lists]
```

## The answer

Answer for the sample: [[], [0], [0, 1], [0], [0, 1, 2, 3]] for n = 5 with edges [[0, 1], [0, 2], [0, 3], [1, 2], [1, 4], [2, 4], [3, 4]]. Node 0 has no arrows pointing into it, so it has no ancestors. Node 4 is reached from 0 directly, and also through 1, 2, and 3, so its ancestors are 0, 1, 2, and 3.

The full accepted solution:

```java
class Solution {
    public ArrayList<ArrayList<Integer>> findAncestors(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] indeg = new int[n];
        for (int u = 0; u < n; u++)
            for (int v : adj.get(u)) indeg[v]++;
        BitSet[] anc = new BitSet[n];
        for (int i = 0; i < n; i++) anc[i] = new BitSet(n);
        ArrayDeque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) if (indeg[i] == 0) q.add(i);
        while (!q.isEmpty()) {
            int u = q.poll();
            for (int v : adj.get(u)) {
                anc[v].set(u);
                anc[v].or(anc[u]);
                if (--indeg[v] == 0) q.add(v);
            }
        }
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            ArrayList<Integer> list = new ArrayList<>();
            for (int b = anc[i].nextSetBit(0); b >= 0; b = anc[i].nextSetBit(b + 1)) list.add(b);
            ans.add(list);
        }
        return ans;
    }
}
```

Code files: [Java](GFG-Ancestor-Nodes-in-DAG.java)
