// GeeksforGeeks. Graph is Tree or Not
// https://www.geeksforgeeks.org/problems/is-it-a-tree/1
//
// QUESTION:
// Given an undirected graph, meaning connections with no direction, decide whether it is a
// tree: every node connected into one piece, with no cycles, meaning no loop back to a
// node already reached.
//
// HOW I SOLVED IT:
// 1. Goal in plain words: say true only when the graph is one connected piece with no
//    loops.
// 2. A tree with V nodes always has exactly V minus 1 edges. Why: each new node needs
//    exactly one edge to join, and any extra edge creates a loop. So a different edge
//    count means false at once.
// 3. Use union find, which simply tracks which nodes are already in the same group. At
//    the start every node is its own group.
// 4. A self loop, an edge from a node to itself, is a cycle, so return false.
// 5. For each edge, find the group of both ends. If they are already the same group, this
//    edge closes a loop, so return false. This also catches repeated edges.
// 6. If the groups differ, merge them, because this edge joins two separate pieces.
// 7. If every edge merges two different groups and there are exactly V minus 1 edges, all
//    nodes end in one group with no loop, so return true.
// 8. Sample check: 4 nodes with edges 0-1, 1-2, 2-3 has 3 edges, each joins a new node,
//    so true. Adding edge 0-2 makes 4 edges, not 3, so false. Submitted on GeeksforGeeks
//    in Java.
//
// Pattern: Graphs: union find cycle check plus edge count
// Complexity: Time O(V + E), Space O(V)
//
class Solution {
    public boolean isTree(int V, int[][] edges) {
        if (edges.length != V - 1) return false;
        int[] parent = new int[V];
        for (int i = 0; i < V; i++) parent[i] = i;
        for (int[] e : edges) {
            int u = e[0], v = e[1];
            if (u == v) return false;
            int ru = find(parent, u);
            int rv = find(parent, v);
            if (ru == rv) return false;
            parent[ru] = rv;
        }
        return true;
    }
    private int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}
