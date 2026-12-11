# 3983. Subsequence After One Replacement

Problem link: https://leetcode.com/problems/subsequence-after-one-replacement/

Difficulty: Medium

Problem Type: Strings

Pattern: Strings (Two Pointers)

Time Complexity: O(|s| + |t|)

Space Complexity: O(|s|)

## The question, in plain words

You are given two strings (words made of lowercase letters), called s and t. You may change at most one letter in s to any letter you like. After that change, can the whole of s be found inside t in order? "Found in order" means a subsequence: the letters of s appear in t in the same order, with possibly other letters of t in between. If yes, return true, otherwise return false.

## Watch the workflow

![Animated workflow](workflow.gif)

## Instructions, step by step

1. If s is longer than t, return false, because a longer word can never fit inside a shorter one in order.
2. Walk through t once from the left, matching the letters of s as early as possible. Remember for each starting part of s where in t its match ends. Matching early leaves the most room for the rest.
3. If every letter of s matched, return true. No replacement was needed.
4. Walk through t once from the right, matching the letters of s from the end as late as possible. Remember for each ending part of s where in t its match starts. Matching late leaves the most room before it.
5. Now try each letter of s as the one replaced letter. The starting part before it already matches early, and the ending part after it already matches late. If there is at least one unused letter of t between those two matches, the replaced letter can become that letter of t, so return true.
6. If no letter position leaves such a free letter of t in the middle, return false.

## Flowchart

```mermaid
flowchart TD
    A[Start with strings s and t] --> B{Is s longer than t?}
    B -- Yes --> C[Return false]
    B -- No --> D[Match s in t from the left, as early as possible]
    D --> E{Did all of s match?}
    E -- Yes --> F[Return true, no replacement needed]
    E -- No --> G[Match s in t from the right, as late as possible]
    G --> H{Is there a letter position whose prefix and suffix matches leave a free t letter between them?}
    H -- Yes --> I[Return true, replace that one letter]
    H -- No --> C
```

## The answer

For the sample s = "cat" and t = "chat", the letter c matches t at position 0, the letter a matches at position 2, and the letter t matches at position 3. All of s is found in t in order, so the answer is true even without using the replacement.

Full accepted Java code:

```java
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        if (n > m) return false;
        int[] pref = new int[n + 1];
        pref[0] = 0;
        int p = 0;
        boolean ok = true;
        for (int i = 0; i < n; i++) {
            if (!ok) { pref[i + 1] = -1; continue; }
            while (p < m && t.charAt(p) != s.charAt(i)) p++;
            if (p == m) { ok = false; pref[i + 1] = -1; }
            else { p++; pref[i + 1] = p; }
        }
        if (ok) return true;
        int[] suff = new int[n + 1];
        suff[n] = m;
        int q = m - 1;
        boolean okR = true;
        for (int i = n - 1; i >= 0; i--) {
            if (!okR) { suff[i] = -1; continue; }
            while (q >= 0 && t.charAt(q) != s.charAt(i)) q--;
            if (q < 0) { okR = false; suff[i] = -1; }
            else { suff[i] = q; q--; }
        }
        for (int k = 0; k < n; k++) {
            int left = pref[k];
            int right = suff[k + 1];
            if (left == -1 || right == -1) continue;
            if (left < right) return true;
        }
        return false;
    }
}
```

Code files: [Java](LeetCode-3983-Subsequence-After-One-Replacement.java) and [Python](leetcode_3983_subsequence_after_one_replacement.py)
