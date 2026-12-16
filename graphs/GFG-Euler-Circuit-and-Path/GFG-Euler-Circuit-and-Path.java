/*
 * Euler Circuit and Path (GeeksforGeeks Problem of the Day, 2026-12-16)
 * https://www.geeksforgeeks.org/problems/euler-circuit-and-path/1
 *
 * QUESTION
 * Given an undirected graph as an adjacency list, decide whether a walk
 * exists that uses every edge exactly once. Return 2 if that walk can
 * return to its start (Euler circuit), 1 if it exists but ends elsewhere
 * (Euler path), and 0 if no such walk exists.
 *
 * HOW I SOLVED IT
 * 1. Count each vertex degree (edges touching it); a self-loop counts 2.
 * 2. Count vertices with odd degree.
 * 3. If there are no edges, return 2.
 * 4. DFS from a vertex with an edge to check all edge vertices are in one
 *    connected piece; if not, return 0.
 * 5. Odd count 0 -> return 2; odd count 2 -> return 1; otherwise 0.
 * 6. Sample check: [[1,2],[0,2],[0,1]] -> 2 and [[1,2],[0],[0]] -> 1,
 *    then submitted on GeeksforGeeks and solved (231/231 test cases).
 *
 * Pattern: Odd degree count plus connectivity check (Euler theorem)
 * Time O(V+E), Space O(V)
 */
import java.util.*;
class Solution {
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int start = -1;
        int odd = 0;
        for (int i = 0; i < n; i++) {
            int deg = 0;
            for (int v : adj.get(i)) deg += (v == i) ? 2 : 1;
            if (deg > 0 && start == -1) start = i;
            if ((deg & 1) == 1) odd++;
        }
        if (start == -1) return 2;
        boolean[] vis = new boolean[n];
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        stack.push(start);
        vis[start] = true;
        while (!stack.isEmpty()) {
            int u = stack.pop();
            for (int v : adj.get(u)) {
                if (!vis[v]) { vis[v] = true; stack.push(v); }
            }
        }
        for (int i = 0; i < n; i++) {
            if (!adj.get(i).isEmpty() && !vis[i]) return 0;
        }
        if (odd == 0) return 2;
        if (odd == 2) return 1;
        return 0;
    }
}
