/*
 * GeeksforGeeks - Longest Cycle in Special Graph
 * Problem URL: https://www.geeksforgeeks.org/problems/length-of-longest-cycle-in-a-graph/1
 *
 * QUESTION:
 * You are given a directed graph, which means every connection has a direction,
 * like a one way street. The graph is special because each node (each numbered
 * point) has at most one outgoing edge (at most one arrow leaving it). The graph
 * is given as an adjacency list: for each node, the list tells you the one node
 * its arrow points to, or the list is empty when the node has no arrow. Find the
 * length, meaning the number of nodes, of the longest cycle, where a cycle is a
 * route that starts at a node, follows arrows, and comes back to the same node.
 * If there is no cycle at all, return -1 (minus one).
 *
 * HOW I SOLVED IT:
 * 1. Count, for every node, how many arrows point into it. This count is called
 *    the indegree of the node.
 * 2. Put every node with indegree zero into a queue. Such a node can never be
 *    part of a cycle, because nothing leads into it.
 * 3. Repeatedly take a node out of the queue, mark it as removed, and remove its
 *    outgoing arrow. That lowers the indegree of the node it pointed to, and if
 *    that count reaches zero, that node joins the queue too. This peels away
 *    every node that only leads into a cycle without being part of one.
 * 4. When the queue is empty, the nodes that were never removed are exactly the
 *    nodes that sit on cycles.
 * 5. Walk each group of remaining nodes once, counting the nodes on that cycle,
 *    and keep the largest count seen.
 * 6. Return the largest count, or -1 if no node remained, which means no cycle.
 * 7. Sample check: for [[5],[0],[4],[1],[6],[6],[3]] the remaining cycle is
 *    0 -> 5 -> 6 -> 3 -> 1 -> 0 with 5 nodes, so the answer is 5, matching the
 *    expected output. The solution was then submitted on GeeksforGeeks, fitted
 *    to the exact class name and function signature shown in the site editor.
 *
 * Pattern: Graphs (peeling nodes with Kahn's algorithm, then counting cycles)
 * Time Complexity: O(V + E), where V is the number of nodes and E is the number
 * of edges - each node and each edge is processed a constant number of times.
 * Space Complexity: O(V) for the indegree counts, the queue, and the visited marks.
 */

import java.util.*;

class Solution {
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] indegree = new int[n];
        for (int i = 0; i < n; i++) {
            for (int v : adj.get(i)) {
                indegree[v]++;
            }
        }
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }
        boolean[] removed = new boolean[n];
        while (!queue.isEmpty()) {
            int u = queue.poll();
            removed[u] = true;
            for (int v : adj.get(u)) {
                indegree[v]--;
                if (indegree[v] == 0) {
                    queue.add(v);
                }
            }
        }
        boolean[] visited = new boolean[n];
        int answer = -1;
        for (int i = 0; i < n; i++) {
            if (removed[i] || visited[i]) {
                continue;
            }
            int current = i;
            int count = 0;
            while (!visited[current]) {
                visited[current] = true;
                count++;
                if (adj.get(current).isEmpty()) {
                    count = 0;
                    break;
                }
                current = adj.get(current).get(0);
            }
            if (count > 0) {
                answer = Math.max(answer, count);
            }
        }
        return answer;
    }
}
