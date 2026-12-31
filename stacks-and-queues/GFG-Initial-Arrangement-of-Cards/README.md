# GFG Initial Arrangement of Cards

Problem link: https://www.geeksforgeeks.org/problems/card-rotation5834/1

Difficulty: Medium
Problem Type: Stacks and Queues
Pattern: Queue Rotation Simulation with a Fenwick Tree (order statistics on empty slots)
Time Complexity: O(n log n), because each of the n cards is placed once, and finding and removing its slot in the Fenwick tree each take logarithmic time.
Space Complexity: O(n), because the answer array and the Fenwick tree each hold one entry per card.

## The question, in plain words

Goal in one line: arrange cards numbered 1 to n in a deck so that a fixed removal process takes them out in the order 1, 2, 3, and so on up to n.

The removal process works like this. For each number k from 1 to n, in order: first move the front card of the deck to the back, one card at a time, exactly k times in total; then remove the card that is now at the front. That removed card must be exactly k. Your job is to find the starting arrangement of the deck that makes this happen for every k. Exactly one valid arrangement exists for every n, and n can be as large as 100000, so simulating card by card with a plain queue is too slow in the worst case.

## Watch the workflow

![Workflow animation](workflow.gif)

## Instructions, step by step

1. Think in terms of empty slots instead of cards. The deck has n positions in a circle of remaining slots. We decide, for k = 1, 2, 3, and so on, which slot card k must sit in, because the process removes card k at step k.
2. Keep a pointer showing where the front of the deck currently is, counted among the slots that are still empty. At the start the front is the first slot.
3. For card k, the process moves k front cards to the back before removing, so the removed slot is k steps ahead of the front among the still empty slots, wrapping around the circle. Compute that position with a remainder operation: add k to the pointer and take the remainder after dividing by the number of empty slots, so the pointer always lands inside the circle.
4. Place card k into that slot in the answer, then mark the slot as filled so it is never chosen again. A Fenwick tree, also called a binary indexed tree, is a data structure that can find the slot with a given rank among empty slots and mark a slot filled, both in logarithmic time, which keeps the whole solution fast for n up to 100000.
5. After removing card k, the new front of the deck is the next empty slot after the removed one, which is exactly where the pointer now sits in the shrunken circle. Continue with k + 1 until every card is placed.
6. Return the filled answer array: it is the starting deck arrangement, front card first.

## Flowchart

```mermaid
flowchart TD
    A[Start: n empty slots in a circle, pointer at the front slot] --> B[For card k from 1 to n]
    B --> C[Move pointer k steps ahead among empty slots, wrapping around]
    C --> D[Place card k in the slot the pointer lands on]
    D --> E[Mark that slot filled in the Fenwick tree]
    E --> F{Are all cards placed?}
    F -- No --> B
    F -- Yes --> G[Return the arrangement: front card first]
```

## The answer

Worked sample: n = 4. The answer arrangement is [2, 1, 4, 3], and here is why it works. For k = 1, move the front card 2 to the back, giving [1, 4, 3, 2], then remove the front card, which is 1, exactly as required. For k = 2, move the front card to the back twice: [4, 3, 2] becomes [3, 2, 4] and then [2, 4, 3], then remove the front card, which is 2. For k = 3, move the front card to the back three times in the two card deck [4, 3]: it becomes [3, 4], then [4, 3], then [3, 4], and removing the front takes out 3. Card 4 is the only card left and comes out last. The cards leave in the order 1, 2, 3, 4, so [2, 1, 4, 3] is the required starting arrangement, matching the sample output.

Full Java code:

```java
class Solution {
    public ArrayList<Integer> rotation(int n) {
        int[] bit = new int[n + 2];
        for (int i = 1; i <= n; i++) {
            bit[i] += 1;
            int j = i + (i & -i);
            if (j <= n) bit[j] += bit[i];
        }
        Integer[] ans = new Integer[n];
        long idx = 0;
        for (int k = 1; k <= n; k++) {
            int m = n - k + 1;
            idx = (idx + k) % m;
            int pos = findByOrder(bit, n, (int) idx + 1);
            ans[pos - 1] = k;
            add(bit, n, pos, -1);
            if (m > 1) idx = idx % (m - 1);
        }
        return new ArrayList<>(Arrays.asList(ans));
    }

    private void add(int[] bit, int n, int i, int delta) {
        for (; i <= n; i += i & -i) bit[i] += delta;
    }

    private int findByOrder(int[] bit, int n, int order) {
        int idx = 0;
        for (int step = Integer.highestOneBit(n); step > 0; step >>= 1) {
            int next = idx + step;
            if (next <= n && bit[next] < order) {
                order -= bit[next];
                idx = next;
            }
        }
        return idx + 1;
    }
}
```

Code files in this folder: [GFG-Initial-Arrangement-of-Cards.java](GFG-Initial-Arrangement-of-Cards.java), plus the animation [workflow.gif](workflow.gif).
