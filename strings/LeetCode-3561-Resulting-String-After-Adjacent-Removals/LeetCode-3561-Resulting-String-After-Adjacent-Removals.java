/*
 * LeetCode 3561. Resulting String After Adjacent Removals (Medium)
 * https://leetcode.com/problems/resulting-string-after-adjacent-removals/
 *
 * QUESTION
 * Given a string of lowercase letters, repeatedly remove a neighbouring pair
 * of letters that are consecutive in the alphabet, in either order. The
 * alphabet is circular, so a and z are consecutive too. Return what is left
 * when no neighbouring pair is consecutive any more.
 *
 * HOW I SOLVED IT (workflow)
 * 1. Keep the letters that survive in a stack, which in the code is a
 *    StringBuilder used only at its end, so the top is its last letter.
 * 2. Read the string left to right, one letter at a time.
 * 3. If the stack is not empty and the new letter differs from the top letter
 *    by 1, or by 25 for the wrap around pair z and a, the two are consecutive.
 * 4. In that case delete the top letter and drop the new letter: they cancel.
 * 5. Otherwise append the new letter to the stack.
 * 6. At the end, the stack contents are the answer.
 * 7. Sample check: "abc" gives "c", "adcb" gives "", "zadb" gives "db".
 *    All three samples pass, then the solution was submitted and accepted.
 *
 * Pattern: Stack, Simulation
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();
        for (char c : s.toCharArray()) {
            int n = st.length();
            if (n > 0) {
                char t = st.charAt(n - 1);
                int d = Math.abs(c - t);
                if (d == 1 || d == 25) { st.deleteCharAt(n - 1); continue; }
            }
            st.append(c);
        }
        return st.toString();
    }
}
