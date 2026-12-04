/*
 * GeeksforGeeks: M Coloring Problem (Medium)
 * https://www.geeksforgeeks.org/problems/m-coloring-problem-1587115620/1
 *
 * QUESTION
 * Given an undirected graph and m colors, decide whether the vertices can
 * be colored so that no edge joins two vertices of the same color.
 * Return true if a valid coloring exists, otherwise false.
 *
 * HOW I SOLVED IT (workflow)
 * 1. This is a yes or no search over assignments, the classic shape for
 *    backtracking: paint one vertex at a time and undo bad choices.
 * 2. Build an adjacency list from the edge list.
 * 3. For the current vertex, try every color from 1 to m that none of its
 *    already painted neighbors uses (the safety check).
 * 4. Paint it and move to the next vertex; if a vertex has no safe color,
 *    step back, clear the previous vertex, and try its next color.
 * 5. Reaching the last vertex with everything painted means a valid
 *    coloring exists: return true. Exhausting the search returns false.
 * 6. Checked against the samples, then submitted.
 *
 * Pattern: backtracking with a safety check.
 * Time: O(m^V) worst case  Space: O(V)
 */
class Solution {
    public boolean graphColoring(int V, int[][] edges, int m) {
        java.util.List<java.util.List<Integer>> adj = new java.util.ArrayList<>();
        for (int i = 0; i < V; i++) adj.add(new java.util.ArrayList<>());
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        int[] color = new int[V];
        return paint(0, V, adj, color, m);
    }

    private boolean paint(int node, int V, java.util.List<java.util.List<Integer>> adj, int[] color, int m) {
        if (node == V) return true;
        for (int c = 1; c <= m; c++) {
            if (safe(node, adj, color, c)) {
                color[node] = c;
                if (paint(node + 1, V, adj, color, m)) return true;
                color[node] = 0;
            }
        }
        return false;
    }

    private boolean safe(int node, java.util.List<java.util.List<Integer>> adj, int[] color, int c) {
        for (int nb : adj.get(node)) if (color[nb] == c) return false;
        return true;
    }
}
