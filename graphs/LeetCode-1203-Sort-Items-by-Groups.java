/*
 * LeetCode 1203. Sort Items by Groups Respecting Dependencies (Hard)
 * https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/
 *
 * Two level topological sort: order the groups, and order the items inside
 * each group, honoring beforeItems edges at both levels.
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
