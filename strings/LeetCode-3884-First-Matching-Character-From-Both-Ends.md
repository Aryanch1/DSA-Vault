# LeetCode 3884. First Matching Character From Both Ends

https://leetcode.com/problems/first-matching-character-from-both-ends/

**Difficulty: Easy**
**Problem type: Strings**
**Pattern:** two pointers walking in from both ends
**Time:** O(n) · **Space:** O(1)

## The question, in plain words

You are given a string of letters. Every position in the string has a mirror position on the other side: position 0 mirrors the last position, position 1 mirrors the second last, and so on. Find the FIRST position whose letter is exactly the same as the letter at its mirror position, and return that position number. If no position matches its mirror, return -1.

## Watch the workflow

![Animated workflow](LeetCode-3884-workflow.gif)

## Instructions, step by step

1. Read the string and count its letters. Call the count n.
2. Start at position 0, the first letter on the left.
3. Find the mirror of your position: mirror position = n - 1 - position.
4. Compare the letter at your position with the letter at the mirror position.
5. If the two letters are the same, stop. Your position is the answer, because you walked from the left, so it is the first match.
6. If the two letters are different, move one position to the right and go back to step 3.
7. If you walk past the last position and nothing ever matched, the answer is -1.

## Flowchart

```mermaid
flowchart TD
    A[START] --> B[Read the string s. Set position i = 0]
    B --> C{Is the letter at position i the SAME as the letter at its mirror position?}
    C -->|YES| D[Return i. That is the answer]
    C -->|NO| E[Move i one step to the right]
    E --> F{Has i walked past the last position?}
    F -->|NO| C
    F -->|YES| G[Return -1. No position matched]
```

## The answer

**Answer for the sample: 1.** In the string "abccbx", position 1 holds the letter b, and its mirror position 4 also holds the letter b. No position before it matches its mirror, so the first matching position, and the answer the code returns, is 1.

The full accepted solution:

```java
class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == s.charAt(n - 1 - i)) return i;
        }
        return -1;
    }
}
```

Code files: [Java](LeetCode-3884-First-Matching-Character-From-Both-Ends.java) · [Python](leetcode_3884_first_matching_character_from_both_ends.py)
