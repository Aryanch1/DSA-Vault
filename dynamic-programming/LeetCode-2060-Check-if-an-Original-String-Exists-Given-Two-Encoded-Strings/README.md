# LeetCode 2060. Check if an Original String Exists Given Two Encoded Strings

Problem link: https://leetcode.com/problems/check-if-an-original-string-exists-given-two-encoded-strings/

Difficulty: Hard
Problem Type: Dynamic Programming
Pattern: Memoised search over two positions plus a length balance (diff)
Time Complexity: O(m * n * D) states, where m and n are the two string lengths and D is the possible balance range (about 2000); each state tries at most 3 ways of splitting a digit run
Space Complexity: O(m * n * D) for the memo table that stores answers to states already tried

## The question, in plain words

Start with an original string, meaning a piece of text made only of lowercase English letters, for example "leetcode". You may encode it like this: split it into pieces, replace some of the pieces with their lengths written as numbers, and join everything back together. So "leetcode" can become "l123e" (the letter l, then pieces of length 1, 2 and 3, then the letter e) or it can become "44" (two pieces of length 4 each).

You are given two encoded strings, s1 and s2. The question asks: could one single original string have produced both of these encodings? Answer true if yes and false if no.

Two things make this tricky. First, a number stands for that many unknown letters, so a number can match any letters at all, but the count of letters must line up exactly. Second, a run of digits can be split into several numbers in different ways: "123" might mean the numbers 1, 2, 3, or 12 then 3, or 1 then 23, or the single number 123. Every split is allowed, and we only need one combination that makes both encodings describe the same original string. Letters that appear in both encodings at the same place of the original string must be the same letter.

## Watch the workflow

![Animated workflow](workflow.gif)

## Instructions, step by step

1. Goal in plain words: decide whether s1 and s2 could both be encodings of one and the same original string.
2. Walk through both encoded strings at the same time. Keep track of three things: how far you are in s1, how far you are in s2, and a balance called diff. A positive diff means s1 has promised that many extra unknown letters that s2 still has to account for. A negative diff means s2 has promised extra unknown letters that s1 must account for. Zero means both sides are even so far.
3. If diff is positive, s2 pays the debt first, because those promised letters come next in the original string. A letter in s2 pays exactly one letter of the debt. A number in s2 promises unknown letters of its own, which reduces the debt by that number, and it may overshoot and flip the debt to the other side. Try every way of splitting the digit run into numbers, because we do not know which split the encoder used.
4. If diff is negative, do the mirror image: s1 pays the debt with its next letter or number, again trying every split of a digit run.
5. If diff is zero, both sides are even, so look at the next character of each. If both are letters, they describe the same letter of the original string, so they must be identical; if they differ, this path is impossible. If one side has a number, that number promises unknown letters and creates a debt for the other side, trying every split.
6. Use memoisation, which means remembering the answer for every state (position in s1, position in s2, balance) you have already tried, so the same state is never solved twice. This is dynamic programming: solving small sub-problems once and reusing their answers.
7. The answer is true only when both encoded strings finish at the same time with a zero balance, meaning every promised letter was matched and no letters are left over. If any path reaches that end, return true; if every path fails, return false.
8. Sample check: s1 is "l123e" and s2 is "44". Splitting 123 as 1, 2, 3 makes s1 describe 8 letters starting with l and ending with e, and s2 describes 4 + 4 = 8 letters, so "leetcode" fits both and the answer is true, matching the sample.

## Flowchart

```mermaid
flowchart TD
    A[Goal: could s1 and s2 encode the same original string?] --> B[Start at the beginning of both, balance diff = 0]
    B --> C{Both strings finished?}
    C -->|Yes| D[Answer is true only if balance is 0]
    C -->|No| E{Is the balance positive, meaning s1 owes letters?}
    E -->|Yes| F[s2 pays: a letter pays 1, a number pays its value, try every digit split]
    E -->|No| G{Is the balance negative, meaning s2 owes letters?}
    G -->|Yes| H[s1 pays: a letter pays 1, a number pays its value, try every digit split]
    G -->|No| I{Balance is 0: what comes next on each side?}
    I -->|Two letters| J{Are the letters identical?}
    J -->|Yes| K[Move both sides forward one letter]
    J -->|No| L[This path is impossible]
    I -->|A number on one side| M[That number creates a debt for the other side, try every digit split]
    F --> N[Remember this state so it is never tried twice]
    H --> N
    K --> N
    M --> N
    N --> C
```

## The answer

For the sample s1 = "l123e" and s2 = "44": the letter l comes first, so the original string starts with l. Splitting the digits 123 as the three numbers 1, 2 and 3 means s1 then promises 1 + 2 + 3 = 6 unknown letters, and the final e is the last letter, giving 8 letters in total. The other encoding, 44, promises 4 + 4 = 8 unknown letters, so the lengths agree and no letters clash. The original string "leetcode" works for both, so the answer is true.

```java
class Solution {
    private String s1, s2;
    private Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        memo = new Boolean[s1.length() + 1][s2.length() + 1][2001];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == s1.length() && j == s2.length()) return diff == 0;
        if (memo[i][j][diff + 1000] != null) return memo[i][j][diff + 1000];
        boolean ans = false;
        if (diff > 0) {
            if (j < s2.length()) {
                char c = s2.charAt(j);
                if (Character.isLetter(c)) {
                    ans = dfs(i, j + 1, diff - 1);
                } else {
                    int v = 0;
                    for (int k = j; k < s2.length() && Character.isDigit(s2.charAt(k)); k++) {
                        v = v * 10 + (s2.charAt(k) - '0');
                        if (dfs(i, k + 1, diff - v)) { ans = true; break; }
                    }
                }
            }
        } else if (diff < 0) {
            if (i < s1.length()) {
                char c = s1.charAt(i);
                if (Character.isLetter(c)) {
                    ans = dfs(i + 1, j, diff + 1);
                } else {
                    int v = 0;
                    for (int k = i; k < s1.length() && Character.isDigit(s1.charAt(k)); k++) {
                        v = v * 10 + (s1.charAt(k) - '0');
                        if (dfs(k + 1, j, diff + v)) { ans = true; break; }
                    }
                }
            }
        } else {
            if (i < s1.length() && j < s2.length()) {
                char a = s1.charAt(i), b = s2.charAt(j);
                if (Character.isLetter(a) && Character.isLetter(b)) {
                    ans = a == b && dfs(i + 1, j + 1, 0);
                } else if (Character.isDigit(a)) {
                    int v = 0;
                    for (int k = i; k < s1.length() && Character.isDigit(s1.charAt(k)); k++) {
                        v = v * 10 + (s1.charAt(k) - '0');
                        if (dfs(k + 1, j, v)) { ans = true; break; }
                    }
                } else {
                    int v = 0;
                    for (int k = j; k < s2.length() && Character.isDigit(s2.charAt(k)); k++) {
                        v = v * 10 + (s2.charAt(k) - '0');
                        if (dfs(i, k + 1, -v)) { ans = true; break; }
                    }
                }
            }
        }
        memo[i][j][diff + 1000] = ans;
        return ans;
    }
}
```

Code files in this folder:
- [Java solution](LeetCode-2060-Check-if-an-Original-String-Exists-Given-Two-Encoded-Strings.java)
- [Python solution](leetcode_2060_check_if_an_original_string_exists_given_two_encoded_strings.py)
