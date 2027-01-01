# LeetCode 278. First Bad Version

Problem link: https://leetcode.com/problems/first-bad-version/

Difficulty: Easy
Problem Type: Searching and Sorting
Pattern: Binary Search (halving a range to find the boundary between good and bad)
Time Complexity: O(log n), because each check halves the range of versions that could still hold the first bad one
Space Complexity: O(1), because only two edge markers are stored, no matter how large n is

## The question, in plain words

Goal in one line: find the first bad version while checking as few versions as possible.

Versions of a product are numbered 1, 2, 3, and so on up to n. At some point a version turned bad, and every version after it is also bad. All versions before that point are good. So the versions look like some good ones first, then one block of bad ones. You are given a helper, `isBadVersion(version)`, that tells you whether one single version is bad. Checking versions one by one from the start would work but is slow when n is huge. The task is to return the number of the first bad version using as few helper calls as possible.

## Watch the workflow

![Animated workflow for First Bad Version](workflow.gif)

## Instructions, step by step

1. Start with the full range of versions, from 1 to n. The first bad version is somewhere inside this range.
2. Pick the version in the middle of the range. Adding the distance between the edges divided by two to the left edge avoids overflow when n is close to the largest possible integer.
3. Ask the helper whether the middle version is bad.
4. If the middle version is bad, the first bad version is the middle one or earlier, so move the right edge of the range to the middle. The middle version stays in the range because it could be the first bad one.
5. If the middle version is good, every version up to and including the middle is good, so move the left edge to one past the middle.
6. Repeat steps 2 to 5. Each round cuts the range roughly in half, which is why so few checks are needed.
7. Stop when the left and right edges meet on the same version. Only one candidate is left, so that version is the first bad one. Return it.

## Flowchart

```mermaid
flowchart TD
    A[Start with the range from version 1 to version n] --> B{Is the range bigger than one version?}
    B -- No --> C[Return the only version left in the range]
    B -- Yes --> D[Pick the version in the middle of the range]
    D --> E{Is the middle version bad?}
    E -- Yes --> F[Move the right edge to the middle version]
    E -- No --> G[Move the left edge to one past the middle version]
    F --> B
    G --> B
```

## The answer

Worked sample: n = 5 and the first bad version is 4, so versions 1, 2, 3 are good and 4, 5 are bad. The range starts as 1 to 5, and the middle is 3. Version 3 is good, so the first bad version must be after 3 and the range becomes 4 to 5. The middle of that range is 4. Version 4 is bad, so the first bad version is 4 or earlier inside the range, and the range shrinks to just 4. Both edges now sit on 4, so the answer is 4, found with only 2 checks.

The full accepted Java code:

```java
public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int lo = 1;
        int hi = n;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (isBadVersion(mid)) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }
}
```

Code files in this folder:

- [LeetCode-278-First-Bad-Version.java](LeetCode-278-First-Bad-Version.java)
- [leetcode_278_first_bad_version.py](leetcode_278_first_bad_version.py)
