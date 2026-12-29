# LeetCode 3530. Maximum Profit from Valid Topological Order in DAG

Problem link: https://leetcode.com/problems/maximum-profit-from-valid-topological-order-in-dag/

Difficulty: Hard
Problem Type: Dynamic Programming
Pattern: DP over Subsets (bitmask dynamic programming on a DAG)
Time Complexity: O(n * 2^n), because there are 2^n subsets of nodes and each subset tries up to n choices for which node goes next.
Space Complexity: O(2^n), because the dp table stores one best-profit number for every subset of nodes.

## The question, in plain words

Goal in one line: order the tasks so every dependency is respected and the total score-times-position profit is as large as possible.

There are n nodes numbered 0 to n - 1. An edge u -> v means node u must come before node v, like a task that must finish before another can start. The graph has no cycles, which is what DAG means (directed acyclic graph: arrows with a direction, and no loop back to the start). Each node i has a score. When we arrange the nodes in a line that respects every edge (this is called a topological order), the node at position p, counting positions from 1, earns its score multiplied by p. Later positions pay more, so we would like high-score nodes late, but the edges may force some nodes early. Return the maximum total profit over all valid orders. The key hint is n <= 22: small enough to try every subset of nodes, since 2^22 is about 4 million.

## Watch the workflow

![Workflow animation](workflow.gif)

## Instructions, step by step

1. For each node, record its prerequisites: the nodes that must come before it. Store them as a bitmask, a number whose bits mark a set of nodes, so checking "are all prerequisites placed?" is one fast bit operation.
2. Build the order one node at a time. A mask (another bitmask) describes exactly which nodes are already placed. dp[mask] means: the best profit we can earn by placing precisely those nodes in the first positions.
3. Start from the empty set: dp[0] = 0, because placing nothing earns nothing.
4. From any placed set, the next position number is the count of placed nodes plus 1. A node may go next only if it is not placed yet and all of its prerequisites are already placed, because placing it earlier would break an edge rule.
5. Placing that node next adds score times the next position to the profit. For every reachable new set, keep the maximum profit over all ways to reach it, because a worse way to reach the same set can never lead to a better final answer: the remaining nodes and positions are identical either way.
6. When every node is placed, dp for the full set holds the best profit over all valid orders. Return it.

## Flowchart

```mermaid
flowchart TD
    A[Start: read nodes, edges, scores] --> B[Record each node's prerequisites as a bitmask]
    B --> C[dp of empty set = 0 profit]
    C --> D{Is there a placed set not processed yet?}
    D -->|Yes| E[Next position = placed count + 1]
    E --> F{Which unplaced node has all prerequisites placed?}
    F --> G[Try placing it next: add score times next position]
    G --> H[Keep the maximum profit for the new set]
    H --> D
    D -->|No| I[Return dp of the full set: best total profit]
```

## The answer

Worked sample: n = 3, edges = [[0,1],[0,2]], score = [1,6,3]. Node 0 must come before both 1 and 2, so position 1 is forced to be node 0, earning 1 x 1 = 1. Then nodes 1 (score 6) and 2 (score 3) are both free. Putting the bigger score later pays more: order [0, 2, 1] earns 1 x 1 + 3 x 2 + 6 x 3 = 1 + 6 + 18 = 25, while [0, 1, 2] earns only 1 + 12 + 9 = 22. The dp table explores both choices for the set after node 0 and keeps 25 for the full set, so the answer is 25. The first sample also matches: n = 2, edges = [[0,1]], score = [2,3] forces [0, 1], earning 2 x 1 + 3 x 2 = 8.

Full Java code:

```java
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];
        for (int[] e : edges) {
            prereq[e[1]] |= 1 << e[0];
        }
        int total = 1 << n;
        int[] dp = new int[total];
        java.util.Arrays.fill(dp, -1);
        dp[0] = 0;
        for (int mask = 0; mask < total; mask++) {
            if (dp[mask] < 0) continue;
            int pos = Integer.bitCount(mask) + 1;
            for (int v = 0; v < n; v++) {
                if ((mask & (1 << v)) != 0) continue;
                if ((prereq[v] & ~mask) != 0) continue;
                int next = mask | (1 << v);
                dp[next] = Math.max(dp[next], dp[mask] + score[v] * pos);
            }
        }
        return dp[total - 1];
    }
}
```

Code files in this folder: [LeetCode-3530-Maximum-Profit-from-Valid-Topological-Order-in-DAG.java](LeetCode-3530-Maximum-Profit-from-Valid-Topological-Order-in-DAG.java) and [leetcode_3530_maximum_profit_from_valid_topological_order_in_dag.py](leetcode_3530_maximum_profit_from_valid_topological_order_in_dag.py), plus the animation [workflow.gif](workflow.gif).
