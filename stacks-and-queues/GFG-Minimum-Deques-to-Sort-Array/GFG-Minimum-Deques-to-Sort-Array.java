/*
 * GeeksforGeeks. Minimum Deques to Sort Array
 * Problem URL: https://www.geeksforgeeks.org/problems/minimum-deques-to-sort-an-array/1
 *
 * QUESTION
 * A deque allows adding at the front end or the back end, never the middle.
 * Read the distinct array left to right; each number goes to the front or
 * back of an existing deque, or starts a new deque. At the end every deque
 * must be increasing, and the deques placed one after another in some order
 * must form the sorted array. Return the minimum number of deques.
 *
 * HOW I SOLVED IT
 * 1. Each deque must hold one unbroken block of neighbouring values in
 *    sorted order, otherwise the blocks overlap when joined.
 * 2. Give each value its rank (place in sorted order) and remember its
 *    original position. Read positions in rank order, smallest first.
 * 3. Inside one deque, each arriving number is the new smallest or new
 *    largest, so arrivals spread outward from the first arrival. Therefore
 *    positions in rank order go down, then up: a valley, never up then down.
 * 4. Cut the positions list into the fewest valley pieces, always taking
 *    the longest valley possible; a piece ends before the first downward
 *    step that follows an upward step. Extending a piece never hurts.
 * 5. Sample check: [3, 6, 0, 9, 5, 4] gives 2 and
 *    [50, 45, 55, 60, 65, 40, 70, 35, 30, 75] gives 1. Both match.
 *    Submission on GeeksforGeeks was pending Google sign-in approval on
 *    2026-12-26; confirm the editor skeleton on the page before submitting.
 *
 * Pattern: Sorted-Order Positions (Valley Segments)
 * Time Complexity: O(n log n) - one sort, then single scans.
 * Space Complexity: O(n) - sorted copy, ranks, and positions.
 */
class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;
        int[] sorted = arr.clone();
        Arrays.sort(sorted);
        Map<Integer, Integer> rank = new HashMap<>();
        for (int i = 0; i < n; i++) {
            rank.put(sorted[i], i);
        }
        int[] pos = new int[n];
        for (int i = 0; i < n; i++) {
            pos[rank.get(arr[i])] = i;
        }
        int ans = 0;
        int i = 0;
        while (i < n) {
            ans++;
            boolean rising = false;
            int j = i;
            while (j + 1 < n) {
                if (pos[j + 1] > pos[j]) {
                    rising = true;
                } else if (rising) {
                    break;
                }
                j++;
            }
            i = j + 1;
        }
        return ans;
    }
}
