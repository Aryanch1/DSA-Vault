/*
 * LeetCode 1791. Find Center of Star Graph
 * Problem URL: https://leetcode.com/problems/find-center-of-star-graph/
 *
 * QUESTION
 * A star graph has one center node connected to every other node, and
 * every other node connects only to the center. Given the list of edges,
 * where each edge is a pair of joined node numbers, return the center
 * node. The input is always a valid star graph with at least 3 nodes.
 *
 * HOW I SOLVED IT
 * 1. The center is part of every edge, so it must be one of the two nodes
 *    in the first edge.
 * 2. For the same reason, the center must be one of the two nodes in the
 *    second edge.
 * 3. So the center is the node common to both edges. The non-common
 *    nodes are leaves, outer nodes that appear in only one edge.
 * 4. If the first node of the first edge appears in the second edge,
 *    return it; otherwise return the second node of the first edge.
 * 5. Sample check: edges = [[1,2],[2,3],[4,2]]. Edge one has 1 and 2,
 *    edge two has 2 and 3, the common node is 2, matching the sample.
 * 6. Submitted on LeetCode in Java and accepted (see the daily log).
 *
 * Pattern: Common Node of the First Two Edges
 * Time Complexity: O(1), because only the first two edges are examined.
 * Space Complexity: O(1), because no extra storage is used.
 */
class Solution {
    public int findCenter(int[][] edges) {
        return (edges[0][0] == edges[1][0] || edges[0][0] == edges[1][1])
                ? edges[0][0]
                : edges[0][1];
    }
}
