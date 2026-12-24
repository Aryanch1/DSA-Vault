// GeeksforGeeks. Longest Equal Subarray with K Increments
// https://www.geeksforgeeks.org/problems/longest-equal-subarray-with-at-most-k-increments/1
//
// QUESTION
// Given an array and a number k, find the longest unbroken piece of the array
// (a subarray) whose numbers can all be made equal using at most k increments
// in total, where one increment raises any single number by 1.
// Numbers can only go up, never down.
//
// HOW I SOLVED IT
// 1. Because numbers can only go up, the cheapest common value for a piece is
//    its biggest number: every smaller number must climb up to that biggest one.
// 2. The cost of a piece is length times its biggest number minus the sum of
//    its numbers, which is exactly the total climbing distance.
// 3. Slide a window over the array: move the right edge one step at a time,
//    adding each new number to the window sum.
// 4. Keep the window maximum with a deque (a double ended queue) that stores
//    positions in decreasing value order, so the front is always the maximum.
// 5. While the window cost is more than k, move the left edge forward,
//    removing numbers from the sum, until the cost fits the budget again.
// 6. After each step the window is affordable, so record its length if it is
//    the longest affordable window seen so far.
// 7. Check the samples: [2,4,8,5,9,6] with k = 6 gives 3 (the piece 8,5,9
//    costs 5), [2,2,4] with k = 10 gives 3, and [1,2,3,4] with k = 2 gives 2.
// 8. Submit the solution on GeeksforGeeks in Java.
//
// Pattern: Sliding Window with Monotonic Deque
// Time: O(n)  Space: O(n)

class Solution {
    public int longestEqualK(int[] arr, int k) {
        ArrayDeque<Integer> dq = new ArrayDeque<>();
        long sum = 0;
        int left = 0, best = 0;
        for (int right = 0; right < arr.length; right++) {
            sum += arr[right];
            while (!dq.isEmpty() && arr[dq.peekLast()] <= arr[right]) dq.pollLast();
            dq.offerLast(right);
            while ((long) (right - left + 1) * arr[dq.peekFirst()] - sum > k) {
                sum -= arr[left];
                if (dq.peekFirst() == left) dq.pollFirst();
                left++;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
