# Majority Element I (Day 1)

Find the value that appears **more than n/2 times** in an array. One such value always exists.

Try it yourself first. Copying solutions is against the Commit45 rules, so write your own code.

Code for all three ways, with a test: [Solution.java](Solution.java). Run it with `java Solution.java`.

## Approach

| Way | Idea | Time | Extra space |
|---|---|---|---|
| 1. Sorting | After sorting, the middle value is the majority | O(n log n) | O(log n) for the sort |
| 2. HashMap | Count each value, stop when a count passes n/2 | O(n) average | O(n) |
| 3. Boyer-Moore | Different values cancel each other, the majority survives | O(n) | O(1) |

Best answer in an interview: start with HashMap or sorting, then improve to Boyer-Moore.

## Boyer-Moore voting

```java
class Solution {
    public int majorityElement(int[] nums) {
        int candidate = 0;
        int count = 0;

        for (int num : nums) {
            if (count == 0) {
                candidate = num;
                count = 1;
            } else if (candidate == num) {
                count++;
            } else {
                count--;
            }
        }
        return candidate;
    }
}
```

Dry run on `[2, 2, 1, 1, 1, 2, 2]`:

| num | candidate | count |
|---|---|---|
| 2 | 2 | 1 |
| 2 | 2 | 2 |
| 1 | 2 | 1 |
| 1 | 2 | 0 |
| 1 | 1 | 1 |
| 2 | 1 | 0 |
| 2 | 2 | 1 |

Answer: `2`.

## HashMap count

```java
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int majorityElement(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        int limit = nums.length / 2;

        for (int num : nums) {
            int current = map.getOrDefault(num, 0) + 1;
            if (current > limit) {
                return num;
            }
            map.put(num, current);
        }
        return -1;
    }
}
```

## Sorting

```java
import java.util.Arrays;

class Solution {
    public int majorityElement(int[] nums) {
        Arrays.sort(nums);
        return nums[nums.length / 2];
    }
}
```

## Notes

- Why sorting works: the majority fills more than half the array, so it must cover the middle.
- Why voting works: each cancel removes two different values. The majority has more copies than all others together, so it cannot be fully cancelled.
- Boyer-Moore is only safe because a majority is promised. Without that promise, count the candidate again to check it.
- `return -1` in the HashMap way is never reached when a majority exists.
- Sorting changes the input array. Say this in an interview.

## Revision points

1. "More than n/2" means only one value can be the majority.
2. Count 0 → take the current value as the new candidate.
3. Same value → count up. Different value → count down.
4. Need O(1) space → Boyer-Moore.
5. Edge case: an array of one element returns that element.

Next: [Kadane's Algorithm](../02-kadanes-algorithm/).
