# GFG. Nth Term of Product Sequence

Problem link: https://www.geeksforgeeks.org/problems/nth-term-in-product-of-previous-k-terms-series/1

Difficulty: Medium
Problem Type: dynamic-programming
Pattern: Sliding-window product with modular inverse
Time complexity: O(n log MOD)
Space complexity: O(n)

## The question, in plain words

You are given the first k numbers of a sequence (a list of numbers in order). Every later number is made by multiplying the k numbers just before it. Find the number at position n, and give the answer modulo 1,000,000,007, which means the remainder after dividing by that big prime number.

## Watch the workflow

Workflow GIF pending: `workflow.gif` is not present yet, so there is nothing to embed today.

## Instructions, step by step

1. Keep a window, meaning the product of the last k numbers. Multiplying them all again for every new number would be slow, so we reuse the product.
2. The first window is the product of all given numbers. That product is the next term.
3. To slide the window one step, multiply by the new term that just entered, and divide by the old term that just left.
4. Division under a modulo uses a modular inverse: a number that undoes multiplication. It exists here because 1,000,000,007 is prime and no term is a multiple of it (the given numbers are smaller than it and at least 1).
5. Repeat until position n, then return that term.

## Flowchart

```mermaid
flowchart TD
    A[Start with given numbers] --> B[Multiply them: first window]
    B --> C[Window product is next term]
    C --> D{Reached position n?}
    D -->|No| E[Multiply by new term, divide by leaving term]
    E --> C
    D -->|Yes| F[Return term n]
```

## The answer

Worked sample: n = 5, arr = [1, 2]. The window starts as 1 x 2 = 2, so term 2 is 2. Slide: 2 x 2 / 1 = 4, term 3 is 4. Slide: 4 x 4 / 2 = 8, term 4 is 8. Slide: 8 x 8 / 2 = 32, term 5 is 32. That matches the sample output 32. This solution was submitted on GeeksforGeeks on 2026-12-25 and passed all 1133 test cases.

Full accepted Java code:

```java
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
```

Code file in this folder: [GFG-Nth-Term-of-Product-Sequence.java](GFG-Nth-Term-of-Product-Sequence.java).
