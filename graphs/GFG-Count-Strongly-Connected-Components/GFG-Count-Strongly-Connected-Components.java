/*
 * GeeksforGeeks. Count Strongly Connected Components (Medium)
 * https://www.geeksforgeeks.org/problems/strongly-connected-components-kosarajus-algo/1
 *
 * QUESTION
 * Given a directed graph as an adjacency list, where adj[i] lists the vertices
 * that vertex i points to with a one way arrow, count the strongly connected
 * components. A strongly connected component is a group of vertices where
 * every vertex can reach every other vertex in the group by following arrows.
 *
 * HOW I SOLVED IT (workflow)
 * 1. First walk: depth first search from every unvisited vertex, recording
 *    each vertex in a finishing order list when its walk is done.
 * 2. Build the reversed graph, with every arrow pointing the opposite way.
 * 3. Second walk: read the finishing order from last to first. Each unvisited
 *    vertex starts one new component, so increase the count by 1.
 * 4. Walk the reversed graph from that vertex and mark everything reachable,
 *    because those vertices all belong to that same component.
 * 5. Return the count.
 * 6. Sample check: [[1],[2],[0,3],[4],[3,5],[]] gives 3 and [[1],[2],[0]]
 *    gives 1. Both samples pass, then the solution was submitted.
 *
 * Pattern: Kosaraju, Depth First Search, Reversed Graph
 * Time: O(V + E)  Space: O(V + E)
 */
import java.util.*;
class Solution {
    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        boolean[] vis = new boolean[V];
        ArrayList<Integer> order = new ArrayList<>();
        for (int i = 0; i < V; i++) if (!vis[i]) {
            ArrayDeque<int[]> stack = new ArrayDeque<>();
            stack.push(new int[]{i, 0}); vis[i] = true;
            while (!stack.isEmpty()) {
                int[] cur = stack.peek(); int node = cur[0];
                if (cur[1] < adj.get(node).size()) {
                    int nb = adj.get(node).get(cur[1]++);
                    if (!vis[nb]) { vis[nb] = true; stack.push(new int[]{nb, 0}); }
                } else { order.add(node); stack.pop(); }
            }
        }
        ArrayList<ArrayList<Integer>> rev = new ArrayList<>();
        for (int i = 0; i < V; i++) rev.add(new ArrayList<>());
        for (int u = 0; u < V; u++) for (int v : adj.get(u)) rev.get(v).add(u);
        Arrays.fill(vis, false); int cnt = 0;
        for (int i = order.size() - 1; i >= 0; i--) {
            int src = order.get(i); if (vis[src]) continue; cnt++;
            ArrayDeque<Integer> st = new ArrayDeque<>(); st.push(src); vis[src] = true;
            while (!st.isEmpty()) { int node = st.pop(); for (int nb : rev.get(node)) if (!vis[nb]) { vis[nb] = true; st.push(nb); } }
        }
        return cnt;
    }
}
