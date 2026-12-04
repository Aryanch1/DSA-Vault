/*
 * GeeksforGeeks: M Coloring Problem (Medium)
 * https://www.geeksforgeeks.org/problems/m-coloring-problem-1587115620/1
 *
 * Can the graph be colored with at most m colors so that no edge joins two
 * vertices of the same color? Try colors vertex by vertex, undo on failure.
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
