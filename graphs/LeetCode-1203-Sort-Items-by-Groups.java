/*
 * LeetCode 1203. Sort Items by Groups Respecting Dependencies (Hard)
 * https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/
 *
 * QUESTION
 * There are n items, each in one of m groups (or no group). beforeItems[i]
 * lists the items that must come before item i. Order all items so that
 * dependencies hold AND items of the same group stay together as one block.
 * Return any valid order, or an empty array if it is impossible.
 *
 * HOW I SOLVED IT (workflow)
 * 1. Dependencies plus an ordering ask means topological sort; the group
 *    block rule means the sort has to happen at TWO levels: groups among
 *    themselves, and items inside each group.
 * 2. Items with group -1 each get their own fresh group id, so every item
 *    belongs to exactly one group.
 * 3. Build two graphs from beforeItems: item edges pre -> i, and a group
 *    edge group[pre] -> group[i] whenever a dependency crosses groups.
 * 4. Topologically sort the group graph and the item graph (Kahn: repeatedly
 *    take zero indegree nodes). If either order comes out short, a cycle
 *    exists and the answer is an empty array.
 * 5. Bucket the item order by group, then emit the buckets in group order;
 *    dependencies hold inside each bucket and blocks stay together.
 * 6. Checked against the samples, then submitted.
 *
 * Pattern: topological sort (Kahn) applied twice.
 * Time: O(V + E)  Space: O(V + E)
 */
import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // items with no group get their own new group
        int g = m;
        for (int i = 0; i < n; i++) if (group[i] == -1) group[i] = g++;

        List<List<Integer>> groupGraph = new ArrayList<>(), itemGraph = new ArrayList<>();
        for (int i = 0; i < g; i++) groupGraph.add(new ArrayList<>());
        for (int i = 0; i < n; i++) itemGraph.add(new ArrayList<>());
        int[] groupIndeg = new int[g], itemIndeg = new int[n];

        for (int i = 0; i < n; i++) {
            for (int pre : beforeItems.get(i)) {
                itemGraph.get(pre).add(i);
                itemIndeg[i]++;
                if (group[pre] != group[i]) {
                    groupGraph.get(group[pre]).add(group[i]);
                    groupIndeg[group[i]]++;
                }
            }
        }

        List<Integer> groupOrder = topo(groupGraph, groupIndeg);
        if (groupOrder.size() != g) return new int[0];
        List<Integer> itemOrder = topo(itemGraph, itemIndeg);
        if (itemOrder.size() != n) return new int[0];

        Map<Integer, List<Integer>> byGroup = new HashMap<>();
        for (int item : itemOrder) byGroup.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);

        int[] ans = new int[n];
        int idx = 0;
        for (int gr : groupOrder) {
            List<Integer> items = byGroup.get(gr);
            if (items != null) for (int item : items) ans[idx++] = item;
        }
        return ans;
    }

    private List<Integer> topo(List<List<Integer>> graph, int[] indeg) {
        List<Integer> order = new ArrayList<>();
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < indeg.length; i++) if (indeg[i] == 0) q.add(i);
        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);
            for (int v : graph.get(u)) if (--indeg[v] == 0) q.add(v);
        }
        return order;
    }
}
