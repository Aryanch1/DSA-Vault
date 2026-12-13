# 1844. Replace All Digits with Characters

Problem link: https://leetcode.com/problems/replace-all-digits-with-characters/

Difficulty: Easy
Problem Type: Strings
Pattern: Strings (simple simulation, one left to right pass)
Time Complexity: O(n), where n is the length of the string
Space Complexity: O(n) for the character array copy of the string

## The question, in plain words

You are given a short string that mixes letters and digits in a fixed pattern. Letters sit at the even positions, which means positions 0, 2, 4 and so on, counting from zero at the first character. Digits sit at the odd positions, which means positions 1, 3, 5 and so on.

Every digit must be replaced by a letter. To find that letter, look at the letter immediately before the digit and move forward in the alphabet by the number the digit shows. For example, if the letter is a and the digit is 1, moving one step forward from a gives b, so the digit becomes b. If the letter is x and the digit is 0, moving zero steps keeps x, so the digit becomes x.

The problem promises that this move forward never goes past the letter z, so you never need to wrap around to the start of the alphabet. Return the full string after every digit has been replaced in this way.

## Watch the workflow

![Animated workflow showing the solution step by step on a sample](workflow.gif)

## Instructions, step by step

1. Copy the string into a character array. A character array is just the string stored as separate characters in a row, which lets you change one position at a time.
2. Start at position 1 and jump by 2 each time, so you visit positions 1, 3, 5 and so on. These odd positions are exactly where the digits sit.
3. At each digit position, read the digit as a number. A digit character like the character 3 is turned into the number 3 by subtracting the character 0 from it.
4. Take the letter just before the digit and add that number to it. In Java, adding a number to a character moves it that many letters forward in the alphabet, so a plus 1 becomes b.
5. Write the new letter into the digit position, replacing the digit.
6. When every odd position has been processed, turn the character array back into a string and return it.

## Flowchart

```mermaid
flowchart TD
    A[Start with the input string] --> B[Copy the string into a character array]
    B --> C[Move to the next odd position, starting at position 1]
    C --> D{Is there another odd position left?}
    D -- No --> E[Turn the array back into a string and return it]
    D -- Yes --> F[Read the digit at this position as a number]
    F --> G[Take the letter just before it and move it forward by that number]
    G --> H[Write the new letter into this position, replacing the digit]
    H --> C
```

## The answer

Worked sample: the input is "a1c1e1" and the expected output is "abcdef".

The first digit is 1 and the letter before it is a. Moving 1 step forward from a gives b, so the string becomes "abc1e1" with the first digit replaced. The second digit is 1 and the letter before it is c. Moving 1 step forward from c gives d. The third digit is 1 and the letter before it is e. Moving 1 step forward from e gives f. Every digit is now replaced and the final string is "abcdef", which matches the expected output.

The full accepted Java code:

```java
class Solution {
    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();
        for (int i = 1; i < chars.length; i += 2) {
            int shift = chars[i] - '0';
            chars[i] = (char) (chars[i - 1] + shift);
        }
        return new String(chars);
    }
}
```

Code files in this folder:

- [Java solution](LeetCode-1844-Replace-All-Digits-with-Characters.java)
- [Python solution](leetcode_1844_replace_all_digits_with_characters.py)
