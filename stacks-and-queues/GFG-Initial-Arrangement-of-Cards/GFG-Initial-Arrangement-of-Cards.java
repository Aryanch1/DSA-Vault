/*
 * GFG Initial Arrangement of Cards
 * Problem URL: https://www.geeksforgeeks.org/problems/card-rotation5834/1
 *
 * QUESTION
 * Given n cards numbered 1 to n, find the starting arrangement of the
 * deck so that this process removes the cards in order 1, 2, 3, ..., n:
 * for each k from 1 to n, move the front card to the back one at a
 * time, k times in total, then remove the front card, which must be k.
 * Exactly one valid arrangement exists for every n, and n can be as
 * large as 100000.
 *
 * HOW I SOLVED IT
 * 1. Think of the deck as n empty slots in a circle and decide which
 *    slot each card k must occupy, because the process removes card k
 *    at step k.
 * 2. Keep a pointer for the current front of the deck, counted among
 *    the slots that are still empty.
 * 3. For card k, moving k front cards to the back means the removed
 *    slot is k steps ahead of the front among empty slots, wrapping
 *    around, so advance the pointer by k and take the remainder after
 *    dividing by the number of empty slots.
 * 4. Place card k in that slot and mark the slot filled. A Fenwick
 *    tree (binary indexed tree) finds the empty slot with a given rank
 *    and marks a slot filled, each in logarithmic time.
 * 5. The new front is the next empty slot after the removed one, which
 *    is where the pointer sits in the shrunken circle, so repeat for
 *    k + 1 until all cards are placed.
 * 6. Sample check: n = 4 gives [2, 1, 4, 3]. Move 1 card to the back
 *    and remove 1, move 2 cards and remove 2, move 3 cards in the
 *    two card deck and remove 3, then 4 remains, matching the sample.
 * 7. Submitted on GeeksforGeeks in Java and accepted (see daily log).
 *
 * Pattern: Queue Rotation Simulation with a Fenwick Tree
 * Time Complexity: O(n log n), because each card is placed once and
 * each Fenwick tree operation takes logarithmic time.
 * Space Complexity: O(n), because the answer and the tree each hold
 * one entry per card.
 */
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
