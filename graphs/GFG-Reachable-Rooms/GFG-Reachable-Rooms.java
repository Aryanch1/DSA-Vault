/*
 * GFG — Reachable Rooms
 * https://www.geeksforgeeks.org/problems/kill-captain-america0228/1
 *
 * QUESTION
 * --------
 * Given a directed graph with n rooms and unidirectional gates as a 2D array gates[][], where each gate connects one room to another, find the number of rooms reachable from every other room.
 *
 * HOW I SOLVED IT
 * ---------------
 * 1. Build the road map and the reversed road map.
 * 2. Order rooms by finishing a depth-first walk.
 * 3. Group rooms that can reach each other both ways into components using the reversed map.
 * 4. Draw arrows between different components.
 * 5. Find the component with no arrows leaving it.
 * 6. If there is exactly one such sink component, every room can reach it, so the answer is how many rooms it holds; otherwise the answer is 0.
 * 7. Sample check: n = 5, gates = [[1,2],[2,3],[3,4],[4,3],[5,4]] -> 2, as expected.
 * 8. Submitted on GeeksforGeeks — Problem Solved Successfully.
 *
 * Pattern: Graphs — Strongly Connected Components / Kosaraju
 * Time: O(n + gates)
 * Space: O(n + gates)
 */

class Solution {
    int reachableRooms(int n, int gates[][]) {
        java.util.ArrayList<java.util.ArrayList<Integer>> g = new java.util.ArrayList<>(), gr = new java.util.ArrayList<>();
        for (int i = 0; i <= n; i++) { g.add(new java.util.ArrayList<>()); gr.add(new java.util.ArrayList<>()); }
        for (int[] e : gates) { g.get(e[0]).add(e[1]); gr.get(e[1]).add(e[0]); }
        boolean[] vis = new boolean[n + 1];
        java.util.ArrayList<Integer> order = new java.util.ArrayList<>();
        for (int s = 1; s <= n; s++) if (!vis[s]) {
            java.util.ArrayDeque<int[]> st = new java.util.ArrayDeque<>();
            st.push(new int[]{s, 0});
            while (!st.isEmpty()) {
                int[] top = st.peek();
                int node = top[0];
                if (top[1] == 0) { if (vis[node]) { st.pop(); continue; } vis[node] = true; }
                if (top[1] < g.get(node).size()) { int nxt = g.get(node).get(top[1]); top[1]++; if (!vis[nxt]) st.push(new int[]{nxt, 0}); }
                else { order.add(node); st.pop(); }
            }
        }
        int[] comp = new int[n + 1]; java.util.Arrays.fill(comp, -1);
        int cid = 0;
        for (int i = order.size() - 1; i >= 0; i--) {
            int s = order.get(i); if (comp[s] != -1) continue;
            java.util.ArrayDeque<Integer> st = new java.util.ArrayDeque<>(); st.push(s); comp[s] = cid;
            while (!st.isEmpty()) { int node = st.pop(); for (int nb : gr.get(node)) if (comp[nb] == -1) { comp[nb] = cid; st.push(nb); } }
            cid++;
        }
        int[] out = new int[cid]; int[] size = new int[cid];
        for (int v = 1; v <= n; v++) size[comp[v]]++;
        for (int[] e : gates) if (comp[e[0]] != comp[e[1]]) out[comp[e[0]]]++;
        int sinks = 0, ans = 0;
        for (int c = 0; c < cid; c++) if (out[c] == 0) { sinks++; ans = size[c]; }
        return sinks == 1 ? ans : 0;
    }
}
