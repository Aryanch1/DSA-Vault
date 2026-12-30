# LeetCode 2053. Kth Distinct String in an Array

Problem link: https://leetcode.com/problems/kth-distinct-string-in-an-array/

Difficulty: Easy
Problem Type: Strings
Pattern: Frequency Counting with a Hash Map (two passes)
Time Complexity: O(n), because the array is walked twice and each hash map operation takes constant time on average.
Space Complexity: O(n), because in the worst case every string is different and the counting map stores one entry per string.

## The question, in plain words

Goal in one line: find the kth string that appears exactly once in the array, counting those one-time strings in the order they appear.

You are given an array (an ordered list) of strings, which are pieces of text, and a whole number k. A string is called distinct in this problem when it appears exactly once in the whole array; note this is stricter than the everyday meaning of distinct, because a string that appears twice does not count at all, not even once. Line up the distinct strings in the order they appear in the array and return the kth one in that line. If the line has fewer than k strings, return an empty string, which is text with nothing in it, written as "".

## Watch the workflow

![Workflow animation](workflow.gif)

## Instructions, step by step

1. Count first, decide later. Walk the array once and count how many times each string appears, storing the counts in a hash map, a lookup table that maps each string to its count. You must finish this count before judging any string, because a string that looks unique early on may appear again later.
2. Walk the array a second time from left to right. The order matters, because the problem ranks distinct strings by where they appear, and this second walk visits them in exactly that order.
3. Each time the current string has a count of exactly 1, it is the next distinct string, so count k down by 1 to mark that one more distinct string has been seen.
4. The moment the countdown reaches 0, the current string is the kth distinct string, so return it immediately; there is no need to look further.
5. If the second walk finishes and the countdown never reached 0, there were fewer than k distinct strings, so return an empty string.

## Flowchart

```mermaid
flowchart TD
    A[Start: read the array and k] --> B[First walk: count how often each string appears]
    B --> C[Second walk: visit strings left to right in order]
    C --> D{Does this string appear exactly once?}
    D -- No --> C
    D -- Yes --> E[Count k down by 1: one more distinct string found]
    E --> F{Has k reached 0?}
    F -- Yes --> G[Return this string: it is the kth distinct string]
    F -- No --> C
    C --> H[Array finished and k never reached 0: return empty string]
```

## The answer

Worked sample: arr = ["d", "b", "c", "b", "c", "a"] and k = 2. The counts are d appears 1 time, b appears 2 times, c appears 2 times, and a appears 1 time. So the distinct strings, in order of appearance, are "d" first and "a" second. Since k is 2, the answer is "a", matching the sample output.

Full Java code:

```java
class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> freq = new HashMap<>();
        for (String s : arr) {
            freq.merge(s, 1, Integer::sum);
        }
        for (String s : arr) {
            if (freq.get(s) == 1 && --k == 0) {
                return s;
            }
        }
        return "";
    }
}
```

Code files in this folder: [LeetCode-2053-Kth-Distinct-String-in-an-Array.java](LeetCode-2053-Kth-Distinct-String-in-an-Array.java) and [leetcode_2053_kth_distinct_string_in_an_array.py](leetcode_2053_kth_distinct_string_in_an_array.py), plus the animation [workflow.gif](workflow.gif).
