# GeeksforGeeks. Minimum Subsets with Distinct

Problem link: https://www.geeksforgeeks.org/problems/minimum-subsets-with-distinct-elements/1

Difficulty: Easy
Problem Type: Arrays
Pattern: Frequency Counting (maximum frequency decides the answer)
Time Complexity: O(n), because each element of the array is counted exactly once.
Space Complexity: O(n), because in the worst case every element is different and the counting map stores one entry per element.

## The question, in plain words

Goal in one line: split the array into as few groups as possible so that no group contains the same number twice, and return how many groups that takes.

You are given an array of whole numbers. Every element must go into exactly one group (the problem calls each group a subset). Inside one group, all numbers must be different: a group may hold 1, 2 and 3, but never 3 and 3 together. Copies of the same number are therefore forced into different groups. The question asks for the smallest number of groups that can hold everything under this rule.

## Watch the workflow

![Workflow animation](workflow.gif)

## Instructions, step by step

1. Count how many times each value appears in the array. Use a hash map, a lookup table from value to count, and walk the array once, adding 1 to the count of each value you see.
2. Find the largest count. Call it k: some value appears k times, and no value appears more often.
3. Realize k is a lower bound, meaning we cannot do better than k groups: the k copies of that most frequent value must all sit in different groups, because a group cannot repeat a value.
4. Realize k groups are also enough: put the first copy of every value in group 1, the second copy of every value in group 2, and so on up to group k. No group repeats a value, because each group receives at most one copy of each value.
5. Since k groups are both necessary and sufficient, return k, the maximum frequency.

## Flowchart

```mermaid
flowchart TD
    A[Start: read the array] --> B[Count how often each value appears]
    B --> C[Find the largest count k]
    C --> D[k copies of that value need k different groups]
    D --> E[k groups also suffice: one copy per group, layer by layer]
    E --> F[Return k as the minimum number of subsets]
```

## The answer

Worked sample: arr = [1, 2, 3, 3]. The counts are 1 appears once, 2 appears once, and 3 appears twice, so the largest count is 2. The two copies of 3 cannot share a group, so at least 2 groups are needed, and 2 groups work, for example [1, 2, 3] and [3]. The answer is 2. The first sample also matches: arr = [1, 2, 3, 4] has every value appearing once, so the largest count is 1 and everything fits in a single group.

Full Java code:

```java
class Solution {
    public int minSubsets(int[] arr) {
        java.util.HashMap<Integer, Integer> freq = new java.util.HashMap<>();
        int best = 0;
        for (int x : arr) {
            int c = freq.merge(x, 1, Integer::sum);
            if (c > best) best = c;
        }
        return best;
    }
}
```

Code files in this folder: [GFG-Minimum-Subsets-with-Distinct.java](GFG-Minimum-Subsets-with-Distinct.java), plus the animation [workflow.gif](workflow.gif).
