# GeeksforGeeks Longest Common Substring

Problem link: https://www.geeksforgeeks.org/problems/longest-common-substring1452/1

Difficulty: Medium
Problem Type: Strings
Pattern: Dynamic programming on matching endings (one rolling row)
Time Complexity: O(n * m) where n and m are the lengths of the two strings
Space Complexity: O(m) for one row of the table

## The question, in plain words

You are given two strings, s1 and s2, which are pieces of text made of English letters. A substring is a piece of neighbouring characters taken from a string in order, with nothing skipped. The question asks: what is the longest piece of text that appears as a substring in both strings? Return only its length, meaning the number of characters, not the piece itself. The comparison is case-sensitive, which means an uppercase letter and its lowercase version count as different characters, so 'A' does not match 'a'. If either string is empty, or no character matches, the answer is 0.

## Watch the workflow

![Animated workflow](workflow.gif)

## Instructions, step by step

1. Goal in plain words: find the length of the longest neighbouring piece of text that appears in both strings.
2. Think about pieces by where they end. For every pair of positions, one in s1 and one in s2, ask: how long is the common piece that ends exactly at these two positions? If the two characters at those positions are different, no common piece can end there, so the length is 0.
3. If the two characters are the same, the common piece ending here is one character longer than the common piece that ended at the previous position of both strings. That earlier answer is the diagonal neighbour in the table, meaning one row up and one column left.
4. This is dynamic programming, which means solving small pieces first and reusing their answers. Each cell of the table only needs the diagonal cell from the row above, so we never need to keep the whole table.
5. Keep just one row of the table. While filling the new row left to right, remember the diagonal value in a variable called prev before it gets overwritten, because the next cell needs it.
6. After computing each cell, compare it with the best answer seen so far and keep the larger one. The final best value is the length of the longest common substring, because every possible common piece ends at some pair of positions and was measured there.
7. Sample check: s1 is "acbc" and s2 is "abc". The piece "bc" ends at the last character of both strings and has length 2, and nothing longer matches, so the answer is 2, matching the sample.

## Flowchart

```mermaid
flowchart TD
    A[Goal: length of longest piece appearing in both strings] --> B[Start with a row of zeros and best answer 0]
    B --> C[Take the next character of s1]
    C --> D[Take the next character of s2]
    D --> E{Are the two characters equal?}
    E -->|Yes| F[Cell becomes diagonal value plus 1]
    E -->|No| G[Cell becomes 0: no common piece ends here]
    F --> H[Update the best answer if this cell is larger]
    G --> I{More characters in s2?}
    H --> I
    I -->|Yes| D
    I -->|No| J{More characters in s1?}
    J -->|Yes| C
    J -->|No| K[Return the best answer]
```

## The answer

For the sample s1 = "acbc" and s2 = "abc": matching endings grow as follows. The 'a' of s1 matches the 'a' of s2, giving length 1. The 'b' near the end of s1 matches the 'b' of s2, giving length 1. The final 'c' of s1 matches the final 'c' of s2, and because the characters just before them ('b' and 'b') also matched, the piece ending there has length 2, which is "bc". No longer piece matches, so the answer is 2.

```java
class Solution {
    public int longCommSubstr(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        int[] dp = new int[m + 1];
        int best = 0;
        for (int i = 1; i <= n; i++) {
            int prev = 0;
            for (int j = 1; j <= m; j++) {
                int temp = dp[j];
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[j] = prev + 1;
                    best = Math.max(best, dp[j]);
                } else {
                    dp[j] = 0;
                }
                prev = temp;
            }
        }
        return best;
    }
}
```

Code files in this folder:
- [Java solution](GFG-Longest-Common-Substring.java)
