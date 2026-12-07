# LeetCode 2086. Minimum Number of Food Buckets to Feed the Hamsters

https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/

Difficulty: Medium

Problem Type: Strings

Pattern: Greedy, One Pass Scan

Time Complexity: O(n), where n is the length of the string

Space Complexity: O(n), for the list that remembers where a bucket was placed (this can be done with the string itself, but the list keeps it clear)

## The question, in plain words

You are given a row of positions written as a string. The letter H means a hamster sits at that position. A dot means the position is empty. You may place a food bucket only on an empty position. A hamster is fed when there is a bucket in the position immediately to its left or immediately to its right. Place as few buckets as possible so that every hamster is fed, and return that number. If some hamster has a hamster on both sides, or a wall on one side and a hamster on the other, it can never be fed, so return -1 (minus one, the signal for impossible).

## Watch the workflow

![Animated workflow](workflow.gif)

## Instructions, step by step

1. Walk through the string from left to right, one position at a time. Keep a list that remembers every position where you placed a bucket, so you can check whether the hamster you are looking at is already fed by a bucket on its left.
2. When you meet a hamster, first check the position on its left. If a bucket is already there, this hamster is fed, so move on and place nothing.
3. If it is not fed yet, prefer placing the new bucket on its right, when the right position exists and is empty. A bucket on the right is the better choice because the next hamster to the right can also eat from that same bucket, which is why this greedy choice (always taking the option that helps the most right now) gives the smallest total.
4. If the right position is not available (it is the end of the string, or a hamster sits there), place the bucket on the left instead, when the left position is empty and does not already hold a bucket.
5. If neither side can hold a bucket, feeding this hamster is impossible, so return -1 right away.
6. When the walk finishes, every hamster is fed. Return the number of buckets you placed, which is the smallest possible number because every bucket was placed only when a hamster truly needed it, and always in the spot that can help the most hamsters.

## Flowchart

```mermaid
flowchart TD
    A[START] --> B[Look at the next position in the string]
    B --> C{Is it a hamster?}
    C -->|NO| B
    C -->|YES| D{Is there already a bucket on its left?}
    D -->|YES| B
    D -->|NO| E{Is the right position empty?}
    E -->|YES| F[Place a bucket on the right and add 1 to the count]
    F --> B
    E -->|NO| G{Is the left position empty and free?}
    G -->|YES| H[Place a bucket on the left and add 1 to the count]
    H --> B
    G -->|NO| I[Return -1 because this hamster can never be fed]
    B --> J{End of the string?}
    J -->|YES| K[Return the bucket count]
```

## The answer

Answer for the sample: hamsters = ".H.H." gives 1. The first hamster sits at position 1. It is not fed yet, and its right position (position 2) is empty, so one bucket goes at position 2. The second hamster sits at position 3, and the bucket at position 2 is on its left, so it is already fed and needs nothing new. One bucket feeds both hamsters, so the answer is 1.

The full accepted solution:

```java
class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        boolean[] bucket = new boolean[n];
        int ans = 0;
        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                if (i > 0 && bucket[i - 1]) continue;
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    bucket[i + 1] = true;
                    ans++;
                } else if (i > 0 && hamsters.charAt(i - 1) == '.' && !bucket[i - 1]) {
                    bucket[i - 1] = true;
                    ans++;
                } else {
                    return -1;
                }
            }
        }
        return ans;
    }
}
```

Code files: [Java](LeetCode-2086-Minimum-Number-of-Food-Buckets-to-Feed-the-Hamsters.java) · [Python](leetcode_2086_minimum_number_of_food_buckets_to_feed_the_hamsters.py)
