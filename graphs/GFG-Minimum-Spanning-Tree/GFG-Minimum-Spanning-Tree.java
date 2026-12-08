import java.util.*;

class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int V = adj.size();
        boolean[] visited = new boolean[V];
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.add(new int[]{0, 0});
        int sum = 0;
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int w = cur[0];
            int u = cur[1];
            if (visited[u]) continue;
            visited[u] = true;
            sum += w;
            for (ArrayList<Integer> edge : adj.get(u)) {
                int v = edge.get(0);
                int wt = edge.get(1);
                if (!visited[v]) pq.add(new int[]{wt, v});
            }
        }
        return sum;
    }
}
