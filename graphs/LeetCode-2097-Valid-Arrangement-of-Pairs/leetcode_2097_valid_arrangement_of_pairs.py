# LeetCode 2097. Valid Arrangement of Pairs (Hard)
# https://leetcode.com/problems/valid-arrangement-of-pairs/
#
# QUESTION
# Given a list of pairs, where each pair has a start number and an end
# number, reorder the pairs so that the end of each pair is exactly the
# start of the next pair. Return any ordering that chains together.
#
# HOW I SOLVED IT (workflow)
# 1. Treat every number as a node and every pair as a directed edge from
#    its start to its end. Chaining the pairs is an Eulerian path: a walk
#    that uses every edge exactly once.
# 2. Build a map from each node to a stack of the nodes its edges point to.
# 3. Count outgoing minus incoming edges per node. A node with balance +1
#    is the start; if none exists, any start works (the walk is a circle).
# 4. Hierholzer walk: follow an unused edge and push the next node; when a
#    node has no unused edges, record it and step back.
# 5. Reverse the recorded nodes; consecutive nodes form the answer pairs.
# 6. Sample check: [[5,1],[4,5],[11,9],[9,4]] gives node order
#    11, 9, 4, 5, 1, so the answer is [[11,9],[9,4],[4,5],[5,1]].
#    All three samples pass, then the solution was submitted and accepted.
#
# Pattern: Eulerian Path, Hierholzer, Depth First Search, Graph
# Time: O(n)  Space: O(n), where n is the number of pairs

from collections import defaultdict, deque
from typing import List


class Solution:
    def validArrangement(self, pairs: List[List[int]]) -> List[List[int]]:
        graph = defaultdict(deque)
        balance = defaultdict(int)
        for start, end in pairs:
            graph[start].append(end)
            balance[start] += 1
            balance[end] -= 1
        start = pairs[0][0]
        for node, bal in balance.items():
            if bal == 1:
                start = node
                break
        stack = [start]
        path = []
        while stack:
            v = stack[-1]
            if graph[v]:
                stack.append(graph[v].pop())
            else:
                path.append(stack.pop())
        path.reverse()
        return [[path[i], path[i + 1]] for i in range(len(pairs))]
