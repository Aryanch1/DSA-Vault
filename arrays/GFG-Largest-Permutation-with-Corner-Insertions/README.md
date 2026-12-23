# GeeksforGeeks. Largest Permutation with Corner Insertions

Problem link: https://www.geeksforgeeks.org/problems/lexicographically-largest-permutation/1

Difficulty: Easy
Problem Type: Arrays
Pattern: Record Maximums (Greedy)
Time Complexity: O(n), where n is the number of elements, because we look at each number once.
Space Complexity: O(n), because the records group, the others group, and the answer together hold every number.

## The question, in plain words

Goal in one line: build the lexicographically largest possible result by adding each number to the front or the back.

We process the given array of positive integers from left to right. The result starts empty. For each number we choose one of two moves: put it at the very beginning of the result, or put it at the very end. Lexicographically largest means we compare two possible results from the first position onward, and the result with the bigger number at the first position where they differ wins, exactly like dictionary order but with numbers. The array has between 1 and 100000 numbers, each between 1 and 1000000000.

## Watch the workflow

![Workflow animation](workflow.gif)

## Instructions, step by step

1. Walk through the array from left to right, remembering the biggest value seen so far.
2. A record is a number that is at least as big as every number before it. When the current number is a record, put it in the records group and update the biggest value.
3. When the current number is not a record, meaning something bigger already came before it, put it in the others group, keeping the original order.
4. Why this works: the biggest number overall must finish first, because the first position matters most, and only a front addition can place it first with nothing added to the front after it. The same argument repeats on the part before it, so exactly the records are the front additions.
5. Front additions appear in the final result in reverse order, because each new front addition jumps ahead of the earlier ones.
6. Back additions keep their original order and sit after the front group.
7. Build the answer as the records in reverse order followed by the others group, and return it.

## Flowchart

```mermaid
flowchart TD
    A[Start: records and others groups are empty] --> B[Take the next number]
    B --> C{Is it at least as big as everything before it?}
    C -->|Yes, it is a record| D[Add it to the records group]
    C -->|No| E[Add it to the others group]
    D --> F{Are there more numbers?}
    E --> F
    F -->|Yes| B
    F -->|No| G[Answer is records reversed, then others]
```

## The answer

Worked sample: arr = [2, 5, 1, 7, 3], and the expected answer is [7, 5, 2, 1, 3]. The records are 2, 5, and 7, because each one is at least as big as everything before it. The others are 1 and 3, in their original order. Reversing the records gives [7, 5, 2], and appending the others gives [7, 5, 2, 1, 3], which matches the sample. The other samples also match: [3, 1, 2, 4] gives [4, 3, 1, 2], and [1, 2, 3, 4] gives [4, 3, 2, 1].

Full accepted Java code:

```java
class Solution {
    public ArrayList<Integer> largestPermutation(int[] arr) {
        ArrayList<Integer> records = new ArrayList<>();
        ArrayList<Integer> others = new ArrayList<>();
        int best = Integer.MIN_VALUE;
        for (int x : arr) {
            if (x >= best) {
                records.add(x);
                best = x;
            } else {
                others.add(x);
            }
        }
        ArrayList<Integer> ans = new ArrayList<>(arr.length);
        for (int i = records.size() - 1; i >= 0; i--) ans.add(records.get(i));
        ans.addAll(others);
        return ans;
    }
}
```

Code files in this folder: [GFG-Largest-Permutation-with-Corner-Insertions.java](GFG-Largest-Permutation-with-Corner-Insertions.java), plus the animation [workflow.gif](workflow.gif).
