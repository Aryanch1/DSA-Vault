# LeetCode 3545. Minimum Deletions for At Most K Distinct Characters

Problem link: https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/description/?envType=daily-question&envId=2026-12-22

Difficulty: Easy
Problem Type: Strings
Pattern: Frequency counting, then greedy removal of the rarest letters
Time Complexity: O(n + 26 log 26), one pass over the string plus sorting at most 26 counts
Space Complexity: O(1), the count array always has 26 slots

## The question, in plain words

You are given a string s made of lowercase English letters, and a number k. Distinct characters means different letters: the string "yyy" has 1 distinct character, the letter y, even though it appears three times.

Your task is to delete some characters, possibly none, so that the string left behind contains at most k different letters. Return the smallest possible number of deletions.

For example, with s = "yyyzz" and k = 1, the string has 2 different letters, y and z, but only 1 may stay. One letter must be deleted completely, every copy of it. Deleting z costs 2 deletions and leaves "yyy". Deleting y would cost 3. So the answer is 2.

## Watch the workflow

![Animated workflow](workflow.gif)

## Instructions, step by step

1. Goal in plain words: keep at most k different letters, deleting as few characters as possible.
2. Count how many times each letter appears in the string. This matters because removing a letter from the final string means deleting every copy of it, so the cost of removing one distinct letter is exactly its count.
3. Sort those counts from smallest to largest. The smallest count is the rarest letter, which is the cheapest letter to remove completely.
4. Work out how many distinct letters must go: the number of different letters present minus k. If that is zero or negative, the string already fits and the answer is 0 deletions.
5. Add up that many of the smallest counts. Those are the rarest letters, and deleting them fully is the cheapest way to reach at most k different letters. Keeping the most frequent letters is always best, because every letter kept saves all of its copies from deletion.
6. Sample check: s = "yyyzz", k = 1. y appears 3 times and z appears 2 times, so there are 2 distinct letters and 2 - 1 = 1 must go. The smallest count is 2, so the answer is 2, which matches the sample.

## Flowchart

```mermaid
flowchart TD
    A[Goal: at most k different letters with fewest deletions] --> B[Count how many times each letter appears]
    B --> C[Collect the counts of letters that appear and sort smallest first]
    C --> D[Letters to remove equals distinct letters minus k]
    D --> E{Is any letter left to remove?}
    E -->|Yes| F[Add the next smallest count to the deletions total]
    F --> E
    E -->|No| G[Return the deletions total]
```

## The answer

For the sample s = "yyyzz", k = 1: y appears 3 times and z appears 2 times. There are 2 different letters but only 1 may stay, so 1 letter must be deleted completely. The rarest letter is z with 2 copies, so deleting both copies of z leaves "yyy" with 1 distinct letter, using 2 deletions. No cheaper option exists, so the answer is 2.

```java
class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }
        java.util.List<Integer> counts = new java.util.ArrayList<>();
        for (int f : freq) {
            if (f > 0) {
                counts.add(f);
            }
        }
        java.util.Collections.sort(counts);
        int distinctToRemove = counts.size() - k;
        int deletions = 0;
        for (int i = 0; i < distinctToRemove; i++) {
            deletions += counts.get(i);
        }
        return deletions;
    }
}
```

Code files in this folder:
- [Java solution](LeetCode-3545-Minimum-Deletions-for-At-Most-K-Distinct-Characters.java)
- [Python solution](leetcode_3545_minimum_deletions_for_at_most_k_distinct_characters.py)
