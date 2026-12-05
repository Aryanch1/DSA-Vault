# LeetCode 3561. Resulting String After Adjacent Removals

https://leetcode.com/problems/resulting-string-after-adjacent-removals/

Difficulty: Medium

Problem Type: Strings

Pattern: Stack, Simulation

Time Complexity: O(n), where n is the length of the string

Space Complexity: O(n), for the stack of kept letters

## The question, in plain words

You are given a string of lowercase letters. Two letters that sit next to each other are removed if they are consecutive in the alphabet, in either order, for example a next to b, or b next to a. The alphabet is circular, meaning it wraps around, so a and z also count as consecutive. When a pair is removed, the letters on either side become neighbours and may now also be removable. Keep removing until no neighbouring pair is consecutive, and return what is left.

## Watch the workflow

![Animated workflow](workflow.gif)

## Instructions, step by step

1. Create an empty stack. A stack is a pile where you can only see and remove the top item, which here is the last letter you kept.
2. Read the string one letter at a time, from left to right.
3. Before keeping the new letter, look at the top letter of the stack, if the stack is not empty.
4. Work out the difference between the two letters. If the difference is 1, or 25 for the wrap around pair z and a, the two letters are consecutive.
5. If they are consecutive, remove the top letter from the stack and do not keep the new letter. The two letters cancel each other.
6. If they are not consecutive, put the new letter on top of the stack and keep it.
7. When every letter has been read, the letters left in the stack, read from bottom to top, are the answer.

## Flowchart

```mermaid
flowchart TD
    A[START] --> B[Create an empty stack of kept letters]
    B --> C[Read the next letter of the string]
    C --> D{Is the stack not empty and is the new letter consecutive with the top letter, difference 1 or 25?}
    D -->|YES| E[Remove the top letter and drop the new letter, they cancel]
    D -->|NO| F[Put the new letter on top of the stack]
    E --> G{Are there more letters to read?}
    F --> G
    G -->|YES| C
    G -->|NO| H[Return the letters left in the stack, bottom to top]
```

## The answer

Answer for the sample: "db". In the string "zadb", z and a are consecutive because the alphabet wraps around, so they are removed. That leaves "db". The letters d and b are not consecutive, so nothing more can be removed and the answer is "db".

The full accepted solution:

```java
class Solution {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();
        for (char c : s.toCharArray()) {
            int n = st.length();
            if (n > 0) {
                char t = st.charAt(n - 1);
                int d = Math.abs(c - t);
                if (d == 1 || d == 25) { st.deleteCharAt(n - 1); continue; }
            }
            st.append(c);
        }
        return st.toString();
    }
}
```

Code files: [Java](LeetCode-3561-Resulting-String-After-Adjacent-Removals.java) · [Python](leetcode_3561_resulting_string_after_adjacent_removals.py)
