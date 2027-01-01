# GeeksforGeeks. Split into Sorted Subsequences

Problem link: https://www.geeksforgeeks.org/problems/split-into-subsequences/1

Difficulty: Medium
Problem Type: Arrays
Pattern: Greedy with a sorted multiset of group tails (patience sorting idea)
Time Complexity: O(n log n), because each of the n numbers does one sorted-map lookup and update, and each of those costs O(log n)
Space Complexity: O(n), because in the worst case every number starts its own group, so up to n group tails are stored

## The question, in plain words

Goal in one line: split all the numbers into the smallest possible number of groups that each strictly go down.

You are given an array of integers. Every element must be placed into a group, called a subsequence, which keeps the original order of the elements but may skip some of them. Inside each group the numbers must be strictly decreasing, which means every number is smaller than the number before it in that group. Equal numbers can never share a group, because equal is not smaller. The task is to return the minimum number of groups needed to place every element.

## Watch the workflow

![Animated workflow for Split into Sorted Subsequences](workflow.gif)

## Instructions, step by step

1. For each group, remember only its last number. That last number is called the tail of the group, and it is the only thing that decides whether the next number can join the group.
2. Keep all group tails in a sorted map that also counts repeats, because two groups can end with the same number and both tails must be remembered.
3. Take the numbers one at a time, in their original order.
4. For the current number, find the smallest tail that is bigger than it. That group can accept the number, because the number is smaller than the tail, so the group stays strictly decreasing.
5. Always choose the smallest fitting tail. This is the key greedy choice: a bigger tail can accept more future numbers than a smaller tail can, so keeping bigger tails free never hurts.
6. If no tail is bigger than the current number, no existing group can take it, so start a new group with this number and increase the group count by one.
7. After placing the number, replace the old tail of its group with the number itself, because the number is now the last element of that group.
8. When every number is placed, return the group count. That count is the minimum, because a new group is started only when the number cannot fit into any existing group.

## Flowchart

```mermaid
flowchart TD
    A[Start with no groups and an empty sorted map of tails] --> B{Are there numbers left to place?}
    B -- No --> C[Return the number of groups]
    B -- Yes --> D[Take the next number]
    D --> E{Is there a group tail bigger than this number?}
    E -- Yes --> F[Put the number in the group with the smallest such tail]
    E -- No --> G[Start a new group with this number]
    F --> H[The number becomes the new tail of its group]
    G --> H
    H --> B
```

## The answer

Worked sample: the array is [3, 5, 1, 2]. The number 3 starts the first group, so the tails are {3}. The number 5 cannot follow 3 because 5 is not smaller than 3, so 5 starts a second group and the tails are {3, 5}. The number 1 fits under the smallest tail bigger than 1, which is 3, so 1 joins the first group making [3, 1], and the tails become {1, 5}. The number 2 fits under the smallest tail bigger than 2, which is 5, so 2 joins the second group making [5, 2]. Every number is placed in 2 groups, so the answer is 2.

The full accepted Java code:

```java
class Solution {
    public int minDecreasingSub(ArrayList<Integer> arr) {
        java.util.TreeMap<Integer, Integer> tails = new java.util.TreeMap<>();
        int count = 0;
        for (int x : arr) {
            Integer key = tails.higherKey(x);
            if (key == null) {
                count++;
            } else {
                int c = tails.get(key);
                if (c == 1) {
                    tails.remove(key);
                } else {
                    tails.put(key, c - 1);
                }
            }
            tails.merge(x, 1, Integer::sum);
        }
        return count;
    }
}
```

Code files in this folder:

- [GFG-Split-Into-Sorted-Subsequences.java](GFG-Split-Into-Sorted-Subsequences.java)
