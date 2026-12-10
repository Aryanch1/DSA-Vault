# 2295. Replace Elements in an Array

Problem link: https://leetcode.com/problems/replace-elements-in-an-array/

Difficulty: Medium

Problem Type: Arrays

Pattern: Arrays (Hash Map)

Time Complexity: O(n + m)

Space Complexity: O(n)

## The question, in plain words

You are given an array (a list) of distinct numbers. You are also given operations, where each operation says replace one number with a new number. The old number is guaranteed to be present and the new number is guaranteed to be absent at that moment. Apply every operation in order and return the final array.

## Watch the workflow

![Animated workflow](workflow.gif)

## Instructions, step by step

1. Make a map (a lookup table) that stores, for each value, the index (position) where it sits.
2. Go through the operations one by one.
3. For an operation, look up the old value in the map to get its index quickly.
4. Write the new value at that index, remove the old value from the map, and add the new value with the same index.
5. After all operations, return the array.

## Flowchart

```mermaid
flowchart TD
    A[Start with array and operations] --> B[Build map from value to its index]
    B --> C{Is there another operation?}
    C -- Yes --> D[Look up old value index in map]
    D --> E[Put new value at that index and update map]
    E --> C
    C -- No --> F[Return the final array]
```

## The answer

For the sample nums = [1,2,4,6] and operations = [[1,3],[4,7],[6,1]], replacing 1 with 3 gives [3,2,4,6], replacing 4 with 7 gives [3,2,7,6], and replacing 6 with 1 gives [3,2,7,1]. So the answer is [3,2,7,1].

Full accepted Java code:

```java
import java.util.*;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> pos = new HashMap<>();
        for (int i = 0; i < nums.length; i++) pos.put(nums[i], i);
        for (int[] op : operations) {
            int idx = pos.remove(op[0]);
            nums[idx] = op[1];
            pos.put(op[1], idx);
        }
        return nums;
    }
}
```

Code files: [Java](LeetCode-2295-Replace-Elements-in-an-Array.java) and [Python](leetcode_2295_replace_elements_in_an_array.py)
