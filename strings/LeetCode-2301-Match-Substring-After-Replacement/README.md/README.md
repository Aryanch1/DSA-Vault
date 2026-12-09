# LeetCode 2301. Match Substring After Replacement

https://leetcode.com/problems/match-substring-after-replacement/

Difficulty: Hard

Problem Type: Strings

Pattern: String Matching with a Replacement Map

Time Complexity: O(n * m), where n is the length of s and m is the length of sub, because every starting position in s is tried and up to m letters are compared

Space Complexity: O(1), for the 128 by 128 replacement table

Status: solution prepared on 2026-12-09 but not yet submitted on LeetCode - sign-in was blocked by a Cloudflare human-verification check that could not be cleared, so this code has not been accepted yet. It will be submitted once sign-in works.

## The question, in plain words

You are given a long string s, a shorter string sub, and a list of replacements. Each replacement says one letter may be changed into another letter. You may change letters of sub using the replacements, leaving the rest as they are. Can sub, after those changes, appear as one unbroken piece inside s? Return true if it can, and false if it cannot.

## Watch the workflow

No workflow GIF was recorded for this solution.

## Instructions, step by step

1. Build a table that records, for every letter, which letters it may be replaced with. A letter may always stay itself.
2. Try every starting position in s where sub could fit, from left to right.
3. At each starting position, compare the letters one by one: the letter in s must either equal the letter in sub, or be a letter that the sub letter may be replaced with.
4. If every letter at some starting position matches, the answer is true. Stop there.
5. If no starting position works all the way through, the answer is false.

## Flowchart

```mermaid
flowchart TD
    A[START] --> B[Build the replacement table from mappings]
    B --> C[Try the next starting position in s]
    C --> D{Does sub fit here?}
    D -->|NO| H[Return false]
    D -->|YES| E[Compare each letter of sub with s]
    E --> F{All letters match or can be replaced?}
    F -->|YES| G[Return true]
    F -->|NO| C
```

## The answer

Answer for the sample: s = "fool3e7e" and sub = "leet". Starting at position 3, the letter 'l' matches 'l', '3' is a replacement for 'e', 'e' matches 'e', and '7' is a replacement for 't'. All four letters match, so the answer is true.

The full solution (prepared, not yet submitted):

```java
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] can = new boolean[128][128];
        for (char[] m : mappings) {
            can[m[0]][m[1]] = true;
        }
        int n = s.length(), m = sub.length();
        for (int i = 0; i + m <= n; i++) {
            boolean ok = true;
            for (int j = 0; j < m; j++) {
                char a = s.charAt(i + j), b = sub.charAt(j);
                if (a != b && !can[b][a]) {
                    ok = false;
                    break;
                }
            }
            if (ok) return true;
        }
        return false;
    }
}
```

Code files: [Java](LeetCode-2301-Match-Substring-After-Replacement.java) · [Python](leetcode_2301_match_substring_after_replacement.py)
