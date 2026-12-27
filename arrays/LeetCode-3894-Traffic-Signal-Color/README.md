# LeetCode 3894. Traffic Signal Color

Problem link: https://leetcode.com/problems/traffic-signal-color/

Difficulty: Easy
Problem Type: Arrays
Pattern: Conditional Range Check (exact values first, then one range)
Time Complexity: O(1), because the code makes only a fixed number of comparisons, no matter what timer is.
Space Complexity: O(1), because the code stores nothing that grows with the input.

## The question, in plain words

Goal in one line: look at the seconds left on a traffic signal and return the word for its state.

You are given a whole number called timer, meaning the seconds remaining on the signal. The rules are exact. If timer is exactly 0, the signal is Green. If timer is exactly 30, the signal is Orange. If timer is more than 30 and at most 90, the signal is Red. Every other value, such as 5 or 91 or 1000, does not match any real state, so the answer is the word Invalid. The value of timer is always between 0 and 1000. The two exact values, 0 and 30, are the traps: 30 is Orange, not Red, because the Red range starts strictly above 30.

## Watch the workflow

![Workflow animation](workflow.gif)

## Instructions, step by step

1. First ask: is timer exactly 0? If yes, return Green, because 0 is the only Green value.
2. Next ask: is timer exactly 30? If yes, return Orange. This check must happen before the Red range check, because 30 sits on the edge of the Red range and must not be treated as Red.
3. Next ask: is timer more than 30 and at most 90? Both halves must be true together. If yes, return Red.
4. If none of the three checks matched, return Invalid, because the number does not describe a real signal state.

## Flowchart

```mermaid
flowchart TD
    A[Start: read timer, the seconds left] --> B{Is timer exactly 0?}
    B -->|Yes| C[Return Green]
    B -->|No| D{Is timer exactly 30?}
    D -->|Yes| E[Return Orange]
    D -->|No| F{Is timer more than 30 and at most 90?}
    F -->|Yes| G[Return Red]
    F -->|No| H[Return Invalid]
```

## The answer

Worked sample: timer = 60, and the expected answer is Red. Timer is not 0, so it is not Green. Timer is not 30, so it is not Orange. Timer is more than 30 and at most 90, so it falls inside the Red range, and the answer is Red. The other sample also matches: timer = 5 is not 0, not 30, and not inside the Red range, so the answer is Invalid. The boundary values behave the same way: 0 gives Green, 30 gives Orange, 90 gives Red, and 91 gives Invalid.

Full Java code (verified locally against both samples and boundaries; Accepted on LeetCode on 2026-12-27, 999/999 testcases, 16 submissions today, darkest green):

```java
class Solution {
    public String trafficSignal(int timer) {
        if (timer == 0) return "Green";
        if (timer == 30) return "Orange";
        if (timer > 30 && timer <= 90) return "Red";
        return "Invalid";
    }
}
```

Code files in this folder: [LeetCode-3894-Traffic-Signal-Color.java](LeetCode-3894-Traffic-Signal-Color.java) and [leetcode_3894_traffic_signal_color.py](leetcode_3894_traffic_signal_color.py), plus the animation [workflow.gif](workflow.gif).
