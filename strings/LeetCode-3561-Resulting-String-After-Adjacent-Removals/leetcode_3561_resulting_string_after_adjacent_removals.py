# LeetCode 3561. Resulting String After Adjacent Removals (Medium)
# https://leetcode.com/problems/resulting-string-after-adjacent-removals/
#
# QUESTION
# Given a string of lowercase letters, repeatedly remove a neighbouring pair
# of letters that are consecutive in the alphabet, in either order. The
# alphabet is circular, so a and z are consecutive too. Return what is left
# when no neighbouring pair is consecutive any more.
#
# HOW I SOLVED IT (workflow)
# 1. Keep the letters that survive in a stack, a list used only at its end.
# 2. Read the string left to right, one letter at a time.
# 3. If the stack is not empty and the new letter differs from the top letter
#    by 1, or by 25 for the wrap around pair z and a, they are consecutive.
# 4. In that case pop the top letter and drop the new letter: they cancel.
# 5. Otherwise append the new letter to the stack.
# 6. At the end, join the stack contents: that is the answer.
# 7. Sample check: "abc" gives "c", "adcb" gives "", "zadb" gives "db".
#
# Pattern: Stack, Simulation
# Time: O(n)  Space: O(n)

class Solution:
    def resultingString(self, s: str) -> str:
        st = []
        for c in s:
            if st:
                d = abs(ord(c) - ord(st[-1]))
                if d == 1 or d == 25:
                    st.pop()
                    continue
            st.append(c)
        return "".join(st)
