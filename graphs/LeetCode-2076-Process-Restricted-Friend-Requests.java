/*
 * LeetCode 2076. Process Restricted Friend Requests (Hard)
 * https://leetcode.com/problems/process-restricted-friend-requests/
 *
 * QUESTION
 * There are n people and a list of restricted pairs who must never end up
 * friends. Process friend requests in order: accept a request unless it
 * would connect a restricted pair, and return true or false for each
 * request.
 *
 * HOW I SOLVED IT (workflow)
 * 1. Read the question and notice friendships merge groups, and a merge is
 *    forbidden if it would put a restricted pair in the same group: this
 *    is Union-Find with a check before each union.
 * 2. Start with every person in their own set; for each request, find the
 *    roots of the two people.
 * 3. If the roots are already the same, the request succeeds with nothing
 *    to merge.
 * 4. Otherwise, test every restriction: if its two people would land in
 *    the two roots (in either order), the request is rejected.
 * 5. If no restriction blocks it, accept the request and union the two
 *    roots.
 * 6. Checked against the samples, then submitted.
 *
 * Pattern: Union-Find (Disjoint Set Union)
 * Time: O(q * r)  Space: O(n)
 */

class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        boolean[] result = new boolean[requests.length];
        for (int j = 0; j < requests.length; j++) {
            int u = requests[j][0], v = requests[j][1];
            int ru = find(parent, u), rv = find(parent, v);
            boolean ok = true;
            if (ru != rv) {
                for (int[] r : restrictions) {
                    int rx = find(parent, r[0]), ry = find(parent, r[1]);
                    if ((rx == ru && ry == rv) || (rx == rv && ry == ru)) {
                        ok = false;
                        break;
                    }
                }
            }
            result[j] = ok;
            if (ok && ru != rv) parent[ru] = rv;
        }
        return result;
    }
    private int find(int[] parent, int x) {
        if (parent[x] != x) parent[x] = find(parent, parent[x]);
        return parent[x];
    }
}
