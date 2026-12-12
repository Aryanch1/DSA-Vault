# LeetCode 3732 — Maximum Product of Three Elements After One Replacement

Problem link: https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/

Difficulty: Medium
Problem type: Arrays
Pattern: Greedy — keep the two largest absolute values
Time complexity: O(n)
Space complexity: O(1)

## The question, in plain words

You are given a list of whole numbers. You must change exactly one number in the list to any whole number between -100,000 and 100,000. After that one change, pick any three different positions in the list and multiply their numbers together. Make that product as large as possible, and return it.

## Instructions, step by step

1. Notice that the changed number should always be as big as allowed, so its size will be 100,000. We can also choose its sign (positive or negative) freely.
2. Because we choose the sign, we can always make the final product positive, so only the sizes of the other two numbers matter, not their signs.
3. So the best plan is: keep the two numbers in the list with the largest sizes (ignoring sign), and change some other number to 100,000 with the sign that makes the product positive.
4. Walk through the list once and remember the largest size and the second largest size seen so far.
5. Multiply those two sizes by 100,000 and return the result. If the second largest size is 0, the answer is automatically 0.

## Flowchart

```mermaid
flowchart TD
    A[Start: read the list nums] --> B[Set largest = 0 and second = 0]
    B --> C[Take the next number and use its size, ignoring sign]
    C --> D{Is this size bigger than largest?}
    D -- Yes --> E[Old largest becomes second, this size becomes largest]
    D -- No --> F{Is this size bigger than second?}
    F -- Yes --> G[This size becomes second]
    F -- No --> H[Keep both values as they are]
    E --> I{More numbers left?}
    G --> I
    H --> I
    I -- Yes --> C
    I -- No --> J[Answer = largest x second x 100000]
    J --> K[Return the answer]
```

## The answer

Worked sample: nums = [-5, 7, 0]. The two largest sizes are 7 and 5. Change the 0 into -100,000 (the sign is chosen so the product is positive). Then 7 x (-5) x (-100,000) = 3,500,000, which matches the sample output. The other samples also check out: [-4, -2, -1, -3] gives 4 x 3 x 100,000 = 1,200,000, and [0, 10, 0] gives 10 x 0 x 100,000 = 0.

Full accepted Java code (submitted and accepted on LeetCode, 821/821 test cases):

```java
class Solution {
    public long maxProduct(int[] nums) {
        long largest = 0, second = 0;
        for (int x : nums) {
            long a = Math.abs((long) x);
            if (a > largest) { second = largest; largest = a; }
            else if (a > second) { second = a; }
        }
        return largest * second * 100000L;
    }
}
```

Code files in this folder:

- [LeetCode-3732-Maximum-Product-of-Three-Elements-After-One-Replacement.java](LeetCode-3732-Maximum-Product-of-Three-Elements-After-One-Replacement.java)
- [leetcode_3732_maximum_product_of_three_elements_after_one_replacement.py](leetcode_3732_maximum_product_of_three_elements_after_one_replacement.py)
