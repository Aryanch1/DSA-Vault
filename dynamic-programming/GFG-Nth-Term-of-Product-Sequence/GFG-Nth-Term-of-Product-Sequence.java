/*
 * GFG. Nth Term of Product Sequence
 * https://www.geeksforgeeks.org/problems/nth-term-in-product-of-previous-k-terms-series/1
 *
 * QUESTION:
 * Given the first k terms of a sequence, every later term is the
 * product of the previous k terms. Find the term at position n,
 * modulo 1,000,000,007.
 *
 * HOW I SOLVED IT:
 * 1. I keep a window: the product of the last k terms, so I never
 *    multiply all k terms again for each new term.
 * 2. The first window is the product of the given terms, and that
 *    product is the next term.
 * 3. To slide the window, I multiply by the new term entering and
 *    divide by the old term leaving.
 * 4. Division under a modulo uses a modular inverse, which exists
 *    because 1,000,000,007 is prime and no term is a multiple of it.
 * 5. Sample check: n = 5, arr = [1, 2] gives 2, 4, 8, 32.
 * 6. Submission: submitted on GeeksforGeeks on 2026-12-25;
 *    Problem Solved Successfully, 1133 / 1133 test cases passed.
 *
 * Pattern: sliding-window product with modular inverse
 * Time complexity: O(n log MOD)
 * Space complexity: O(n)
 */

class Solution {
    private static final long MOD = 1000000007L;

    public int findNthTerm(int n, int[] arr) {
        int k = arr.length;
        long[] f = new long[n + 1];
        long window = 1;
        for (int i = 0; i < k; i++) {
            f[i] = arr[i] % MOD;
            window = window * f[i] % MOD;
        }
        for (int i = k; i <= n; i++) {
            f[i] = window;
            if (i == n) break;
            window = window * f[i] % MOD;
            window = window * modPow(f[i - k], MOD - 2) % MOD;
        }
        return (int) f[n];
    }

    private long modPow(long base, long exp) {
        long result = 1;
        while (exp > 0) {
            if ((exp & 1) == 1) result = result * base % MOD;
            base = base * base % MOD;
            exp >>= 1;
        }
        return result;
    }
}
