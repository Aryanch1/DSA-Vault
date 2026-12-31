# LeetCode 1791. Find Center of Star Graph

Problem link: https://leetcode.com/problems/find-center-of-star-graph/

Difficulty: Easy
Problem Type: Graphs
Pattern: Common Node of the First Two Edges
Time Complexity: O(1), because only the first two edges are looked at, no matter how many edges there are.
Space Complexity: O(1), because no extra storage is used beyond the input.

## The question, in plain words

Goal in one line: find the one node in the middle of a star shaped graph, the node that every other node connects to.

A graph is a set of points called nodes joined by lines called edges. A star graph is a special shape: one center node in the middle, and every other node connects only to that center, like spokes of a wheel. You are given the list of edges, where each edge is a pair of node numbers that are joined. Return the number of the center node. The input is guaranteed to be a valid star graph with at least 3 nodes, so there are always at least two edges.

## Watch the workflow

![Workflow animation](workflow.gif)

## Instructions, step by step

1. Look at the first edge. The center must be one of its two nodes, because the center is part of every edge in a star graph.
2. Look at the second edge. The center must also be one of its two nodes, for the same reason.
3. The center is therefore the node that appears in both edges. The other node in each edge is a leaf, meaning an outer node that appears in only that one edge, so it cannot be the center.
4. Check whether the first node of the first edge appears anywhere in the second edge. If yes, it is the common node, so return it.
5. If no, the second node of the first edge must be the common one, so return that instead. One of the two cases must happen, because the center is in both edges.

## Flowchart

```mermaid
flowchart TD
    A[Start: read the list of edges] --> B[Take the first edge: the center is one of its two nodes]
    B --> C[Take the second edge: the center is also one of its two nodes]
    C --> D{Does the first node of edge one appear in edge two?}
    D -- Yes --> E[Return that node: it is in both edges, so it is the center]
    D -- No --> F[Return the second node of edge one: it must be the common node]
```

## The answer

Worked sample: edges = [[1, 2], [2, 3], [4, 2]]. The first edge joins nodes 1 and 2, so the center is 1 or 2. The second edge joins nodes 2 and 3, so the center is 2 or 3. The only node in both edges is 2, so the answer is 2, matching the sample output. Node 2 indeed connects to 1, 3, and 4, while every other node connects only to 2.

Full Java code:

```java
class Solution {
    public int findCenter(int[][] edges) {
        return (edges[0][0] == edges[1][0] || edges[0][0] == edges[1][1])
                ? edges[0][0]
                : edges[0][1];
    }
}
```

Code files in this folder: [LeetCode-1791-Find-Center-of-Star-Graph.java](LeetCode-1791-Find-Center-of-Star-Graph.java) and [leetcode_1791_find_center_of_star_graph.py](leetcode_1791_find_center_of_star_graph.py), plus the animation [workflow.gif](workflow.gif).
