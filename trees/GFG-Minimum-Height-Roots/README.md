# GFG — Minimum Height Roots

Problem link: https://www.geeksforgeeks.org/problems/minimum-height-roots/1

Difficulty: Medium

Problem type: Trees

Pattern: Leaf peeling (topological removal, layer by layer)

Time complexity: O(n)

Space complexity: O(n)

## The question, in plain words

You are given a tree: a set of nodes connected by edges, with no cycles. The input `adj` lists, for each node, which other nodes it is connected to. If you pick one node as the root (the top of the tree), the height of the tree is the longest distance from that root down to any other node. Find every node that gives the smallest possible height when used as the root, and return those nodes in increasing order.

## Instructions, step by step

1. The best roots are the middle nodes of the tree. A leaf (a node with only one connection) can never be a best root unless the tree is tiny, because starting at an edge makes the far side very deep.
2. So we peel the tree from the outside in, like peeling an onion. First, collect all the leaves.
3. Remove all those leaves at the same time. Their neighbors lose one connection each, and any neighbor that is now left with only one connection becomes a new leaf.
4. Repeat this layer by layer: remove the current leaves, find the new leaves, and keep going.
5. Stop when only one or two nodes are left. Those last nodes are the middle of the tree, so they are exactly the roots that give the minimum height.
6. Special case: if the tree has only one node, that node is the answer.

## Flowchart

```mermaid
flowchart TD
    A[Start: read the adjacency list adj] --> B{Only one node?}
    B -- Yes --> C[Answer is node 0]
    B -- No --> D[Count connections for every node]
    D --> E[Put all leaves, nodes with one connection, in a queue]
    E --> F{More than two nodes left?}
    F -- Yes --> G[Remove this whole layer of leaves]
    G --> H[Neighbors that now have one connection become new leaves]
    H --> F
    F -- No --> I[The one or two nodes left are the answer]
    I --> J[Sort them and return]
```

## The answer

Worked sample: adj = [[2], [2], [0, 1, 3], [2, 4], [3]], which is the path 0-2-3-4 with an extra leaf 1 hanging off node 2. The first leaves are 0, 1 and 4. Removing them leaves nodes 2 and 3, and each now has one connection. Only two nodes remain, so we stop: the answer is [2, 3], matching the sample output. Rooting at 2 or 3 gives height 2, and no other root does better.

Full accepted Java code (submitted and accepted on GeeksforGeeks, 235/235 test cases):

```java
import java.util.*;

class Solution {
    public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        ArrayList<Integer> res = new ArrayList<>();
        if (n == 1) { res.add(0); return res; }
        int[] degree = new int[n];
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            degree[i] = adj.get(i).size();
            if (degree[i] == 1) q.add(i);
        }
        int remaining = n;
        while (remaining > 2) {
            int sz = q.size();
            remaining -= sz;
            for (int i = 0; i < sz; i++) {
                int leaf = q.poll();
                for (int nb : adj.get(leaf)) {
                    if (--degree[nb] == 1) q.add(nb);
                }
            }
        }
        res.addAll(q);
        Collections.sort(res);
        return res;
    }
}
```

Code files in this folder:

- [GFG-Minimum-Height-Roots.java](GFG-Minimum-Height-Roots.java)
