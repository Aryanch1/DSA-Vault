# LeetCode 2097. Valid Arrangement of Pairs

https://leetcode.com/problems/valid-arrangement-of-pairs/

Difficulty: Hard

Problem Type: Graphs

Pattern: Eulerian Path, Hierholzer, Depth First Search, Graph

Time Complexity: O(n), where n is the number of pairs

Space Complexity: O(n), for the graph, the walk stack, and the recorded path

## The question, in plain words

You are given a list of pairs. Each pair has a start number and an end number. Reorder the pairs so they form one unbroken chain: the end number of each pair must be exactly the start number of the pair that comes after it. Return any ordering that works. The input is always made so that at least one valid ordering exists.

## Watch the workflow

![Animated workflow](workflow.gif)

## Instructions, step by step

1. Treat every number as a node, which means a point in a graph (a map of points joined by arrows).
2. Treat every pair as a directed edge, which means a one way arrow from its start number to its end number. Chaining all the pairs is now the same problem as walking along every arrow exactly once. A walk that uses every arrow exactly once is called an Eulerian path.
3. Build a map that, for each node, holds a stack (a pile you can only take from the top) of the nodes its arrows point to.
4. For each node, count its balance: arrows going out minus arrows coming in. A node with balance plus 1 has one extra outgoing arrow, so the walk must start there. If no node has balance plus 1, the walk is a closed circle and the first pair start works as the start.
5. Walk using the Hierholzer method, named after the person who described it: keep a stack of nodes for the walk. Look at the top node. If it still has an unused arrow, follow that arrow and push the node it lands on. If it has no unused arrows left, it is a dead end, so record it in the path list and remove it from the stack.
6. When the stack is empty, reverse the recorded path. The nodes now appear in walk order.
7. Read the reversed path two nodes at a time: each neighbouring pair of nodes is one of the original pairs, in the correct chained order. Return those pairs.

## Flowchart

```mermaid
flowchart TD
    A[START] --> B[Build the graph: each pair is an arrow from start to end]
    B --> C[Count each node balance: arrows out minus arrows in]
    C --> D[Start at the node with balance plus 1, or the first pair start if none]
    D --> E[Push the start node on the walk stack]
    E --> F{Does the top node still have an unused arrow?}
    F -->|YES| G[Follow one unused arrow and push the node it lands on]
    G --> F
    F -->|NO| H[Record the top node in the path and pop it off the stack]
    H --> I{Is the walk stack empty?}
    I -->|NO| F
    I -->|YES| J[Reverse the path and return each neighbouring pair of nodes]
```

## The answer

Answer for the sample: [[11,9],[9,4],[4,5],[5,1]]. Starting at node 11, the walk follows the arrows 11 to 9, 9 to 4, 4 to 5, and 5 to 1. Every pair is used exactly once, and the end of each pair is the start of the next one, so the chain is valid.

The full accepted solution:

```java
class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, ArrayDeque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> balance = new HashMap<>();
        for (int[] p : pairs) {
            graph.computeIfAbsent(p[0], k -> new ArrayDeque<>()).push(p[1]);
            balance.put(p[0], balance.getOrDefault(p[0], 0) + 1);
            balance.put(p[1], balance.getOrDefault(p[1], 0) - 1);
        }
        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> e : balance.entrySet()) {
            if (e.getValue() == 1) { start = e.getKey(); break; }
        }
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        List<Integer> path = new ArrayList<>();
        stack.push(start);
        while (!stack.isEmpty()) {
            int v = stack.peek();
            ArrayDeque<Integer> adj = graph.get(v);
            if (adj != null && !adj.isEmpty()) {
                stack.push(adj.pop());
            } else {
                path.add(stack.pop());
            }
        }
        Collections.reverse(path);
        int[][] ans = new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }
        return ans;
    }
}
```

Code files: [Java](LeetCode-2097-Valid-Arrangement-of-Pairs.java) · [Python](leetcode_2097_valid_arrangement_of_pairs.py)
