/*
 * LeetCode 2097. Valid Arrangement of Pairs (Hard)
 * https://leetcode.com/problems/valid-arrangement-of-pairs/
 *
 * QUESTION
 * Given a list of pairs, where each pair has a start number and an end
 * number, reorder the pairs so that the end of each pair is exactly the
 * start of the next pair. Return any ordering that chains together like
 * this. The input always has at least one valid ordering.
 *
 * HOW I SOLVED IT (workflow)
 * 1. Treat every number as a node (a point) and every pair as a directed
 *    edge (a one way arrow) from its start to its end. Chaining the pairs
 *    is the same as walking every arrow exactly once, which is called an
 *    Eulerian path.
 * 2. Build a map from each node to a stack of the nodes its arrows point to.
 * 3. Count, for each node, outgoing arrows minus incoming arrows. A node
 *    with balance +1 is where the walk must start; if none exists, the
 *    walk is a circle and any start works.
 * 4. Walk with a stack (Hierholzer method): follow an unused arrow and push
 *    the next node; when a node has no unused arrows left, record it and
 *    step back. A node is only recorded when it is a dead end, which is
 *    what makes the order come out correct.
 * 5. Reverse the recorded nodes; consecutive nodes in that list are the
 *    pairs, in the valid order.
 * 6. Sample check: [[5,1],[4,5],[11,9],[9,4]] gives the node order
 *    11, 9, 4, 5, 1, so the answer is [[11,9],[9,4],[4,5],[5,1]].
 *    All three samples pass, then the solution was submitted and accepted.
 *
 * Pattern: Eulerian Path, Hierholzer, Depth First Search, Graph
 * Time: O(n)  Space: O(n), where n is the number of pairs
 */
import java.util.*;
class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, ArrayDeque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> balance = new HashMap<>();
        for (int[] p : pairs) {
            graph.computeIfAbsent(p[0], k -> new ArrayDeque<>()).push(p[1]);
            balance.put(p[0], balance.getOrDefault(p[0], 0) + 1);
            balance.put(p[1], balance.getOrDefault(p[1], 0) - 1);
        }
        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> e : balance.entrySet()) {
            if (e.getValue() == 1) { start = e.getKey(); break; }
        }
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        List<Integer> path = new ArrayList<>();
        stack.push(start);
        while (!stack.isEmpty()) {
            int v = stack.peek();
            ArrayDeque<Integer> adj = graph.get(v);
            if (adj != null && !adj.isEmpty()) {
                stack.push(adj.pop());
            } else {
                path.add(stack.pop());
            }
        }
        Collections.reverse(path);
        int[][] ans = new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }
        return ans;
    }
}
