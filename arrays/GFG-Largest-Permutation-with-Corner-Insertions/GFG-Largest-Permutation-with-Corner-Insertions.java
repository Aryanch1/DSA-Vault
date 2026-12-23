// GeeksforGeeks. Largest Permutation with Corner Insertions
// https://www.geeksforgeeks.org/problems/lexicographically-largest-permutation/1
//
// QUESTION
// Process the array left to right, adding each number to the front or the back of the result, so the final result is lexicographically largest, meaning biggest at the earliest position where results differ.
//
// HOW I SOLVED IT
// 1. Walk through the array from left to right and remember the biggest value seen so far.
// 2. If the current number is at least that biggest value, it is a record, meaning nothing before it is bigger, so put it in the records group.
// 3. Otherwise put the number in the others group, keeping the original order.
// 4. Records are exactly the numbers added to the front, so they appear in the final result in reverse order, biggest first.
// 5. Append the others group after the reversed records, because back additions keep their order.
// 6. Check the samples: 3,1,2,4 gives 4,3,1,2 and 2,5,1,7,3 gives 7,5,2,1,3, matching the problem statement.
// 7. Submit the solution on GeeksforGeeks in Java.
//
// Pattern: Record Maximums (Greedy)
// Time: O(n)  Space: O(n)

class Solution {
    public ArrayList<Integer> largestPermutation(int[] arr) {
        ArrayList<Integer> records = new ArrayList<>();
        ArrayList<Integer> others = new ArrayList<>();
        int best = Integer.MIN_VALUE;
        for (int x : arr) {
            if (x >= best) {
                records.add(x);
                best = x;
            } else {
                others.add(x);
            }
        }
        ArrayList<Integer> ans = new ArrayList<>(arr.length);
        for (int i = records.size() - 1; i >= 0; i--) ans.add(records.get(i));
        ans.addAll(others);
        return ans;
    }
}
