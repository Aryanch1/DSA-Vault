# LeetCode 1961. Check If String Is a Prefix of Array

Problem link: https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/

Difficulty: Easy
Problem Type: Strings
Pattern: Build the joined prefix word by word and compare lengths
Time Complexity: O(n) where n is the total length of the words checked
Space Complexity: O(n) for the joined string being built

## The question, in plain words

You are given a target string s, which is a piece of text, and an array called words, which is an ordered list of smaller pieces of text. Joining words together end to end, with nothing in between, is called concatenation. The question asks: can s be made exactly by joining the first k words of the list, in order, for some positive k, meaning at least one word and no more than all the words? You may stop after any whole word, but you may not skip a word, reorder words, or stop in the middle of a word. Return true if it can be done and false otherwise.

## Watch the workflow

![Animated workflow](workflow.gif)

## Instructions, step by step

1. Goal in plain words: check whether joining some number of the first words, whole and in order, gives exactly the target string s.
2. Start with an empty joined string. This is the text built so far, and it starts empty because no words have been taken yet.
3. Take the words one at a time, in order, and append each word to the end of the joined string. Why in order: the rules only allow the first k words in their given order.
4. After adding each word, compare the length of the joined string with the length of s. Length means the number of characters.
5. If the lengths are exactly equal, this is the only moment the answer could be true, so compare the two strings character by character and return whether they are identical.
6. If the joined string is already longer than s, it can never shrink back, so no later stopping point can match s. Return false right away.
7. If the joined string is still shorter than s, keep going and add the next word, because we have not reached the target length yet.
8. If every word has been added and the joined string is still shorter than s, there is nothing left to add, so return false.
9. Sample check: s is "iloveleetcode" and words are ["i", "love", "leetcode", "apples"]. Joining gives "i" (too short), then "ilove" (too short), then "iloveleetcode" (same length as s and identical), so return true, matching the sample. Submitted on LeetCode in Java.

## Flowchart

```mermaid
flowchart TD
    A[Start with an empty joined string] --> B[Take the next word in order]
    B --> C[Append the word to the joined string]
    C --> D{Same length as the target s?}
    D -->|Yes| E[Return whether the joined string equals s]
    D -->|No| F{Longer than s already?}
    F -->|Yes| G[Return false: it can never shrink back]
    F -->|No| H{Any words left?}
    H -->|Yes| B
    H -->|No| I[Return false: ran out of words]
```

## The answer

For the sample s = "iloveleetcode" with words ["i", "love", "leetcode", "apples"]: after "i" the joined text is "i", shorter than s, so continue. After "love" it is "ilove", still shorter, so continue. After "leetcode" it is "iloveleetcode", exactly the same length as s, and the characters match exactly, so the answer is true. The fourth word "apples" is never needed.

```java
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        for (String w : words) {
            sb.append(w);
            if (sb.length() == s.length()) {
                return sb.toString().equals(s);
            }
            if (sb.length() > s.length()) {
                return false;
            }
        }
        return false;
    }
}
```

Code files in this folder:
- [Java solution](LeetCode-1961-Check-If-String-Is-a-Prefix-of-Array.java)
- [Python solution](leetcode_1961_check_if_string_is_a_prefix_of_array.py)
