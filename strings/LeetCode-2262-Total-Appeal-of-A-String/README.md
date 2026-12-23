# LeetCode 2262. Total Appeal of A String

Problem link: https://leetcode.com/problems/total-appeal-of-a-string/

Difficulty: Hard
Problem Type: Strings
Pattern: Last Occurrence Contribution
Time Complexity: O(n), where n is the length of the string, because we look at each letter once.
Space Complexity: O(1), because we only store one previous position for each of the 26 lowercase letters.

## The question, in plain words

Goal in one line: add up the appeal of every substring of the given string.

A substring is one unbroken piece of the string, for example "bbc" inside "abbca". The appeal of a substring is how many different letters it contains, so "bbc" has appeal 2 because it contains b and c. We must add the appeal of every possible substring and return that total. The string has between 1 and 100000 lowercase English letters, so checking every substring one by one would be far too slow.

## Watch the workflow

![Workflow animation](workflow.gif)

## Instructions, step by step

1. Remember, for each of the 26 letters, the most recent position where it appeared. Before the walk starts, write minus one for every letter, meaning "not seen yet", because real positions start at 0.
2. Walk through the string from left to right, one letter at a time. Call the current position i, counting from 0.
3. Count how many substrings see this letter as a brand new letter. The substring must start after the previous occurrence of this same letter, and at or before i, which gives i minus the previous position choices for the start.
4. The substring can end at i or at any later position, which gives n minus i choices for the end, where n is the string length.
5. Multiply the start choices by the end choices. That product is exactly how many substrings gain one extra different letter because of this occurrence, so add it to the answer.
6. Update the remembered position of this letter to i, then move to the next letter.
7. When the walk ends, the answer holds the appeal of every substring added together, because each substring was counted once for each different letter inside it.

## Flowchart

```mermaid
flowchart TD
    A[Start: remember no letter seen yet, answer is 0] --> B[Take the next letter at position i]
    B --> C[Count start choices after the previous same letter]
    C --> D[Count end choices from i to the end]
    D --> E[Add start choices times end choices to the answer]
    E --> F[Remember i as the latest position of this letter]
    F --> G{Are there more letters?}
    G -->|Yes| B
    G -->|No| H[Return the answer]
```

## The answer

Worked sample: s = "abbca", and the expected answer is 28. The first a adds 1 times 5 = 5. The first b adds 2 times 4 = 8, taking the total to 13. The second b adds 1 times 3 = 3, because substrings starting at or before the first b already count b, taking the total to 16. The c adds 4 times 2 = 8, taking the total to 24. The last a adds 4 times 1 = 4, because the start must come after the first a. The final total is 28, which matches the sample. The second sample, s = "code", gives 20 the same way.

Full accepted Java code:

```java
class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] last = new int[26];
        java.util.Arrays.fill(last, -1);
        long ans = 0;
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            ans += (long) (i - last[c]) * (n - i);
            last[c] = i;
        }
        return ans;
    }
}
```

Code files in this folder: [LeetCode-2262-Total-Appeal-of-A-String.java](LeetCode-2262-Total-Appeal-of-A-String.java) and [leetcode_2262_total_appeal_of_a_string.py](leetcode_2262_total_appeal_of_a_string.py), plus the animation [workflow.gif](workflow.gif).
