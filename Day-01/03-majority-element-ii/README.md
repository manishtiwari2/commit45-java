# Majority Element II (Day 1)

Find every value that appears **more than n/3 times** in an array.

Example: `[1, 1, 1, 3, 3, 2, 2, 2]` gives `1` and `2`.

Try it yourself first. Copying solutions is against the Commit45 rules, so write your own code.

Code for all three ways, with a test: [Solution.java](Solution.java). Run it with `java Solution.java`.

## Approach

| Way | Idea | Time | Extra space |
|---|---|---|---|
| 1. Brute force | Count each value with a second loop | O(n²) | O(1) |
| 2. HashMap | Count each value, add it when it reaches n/3 + 1 | O(n) average | O(n) |
| 3. Boyer-Moore, two candidates | Vote for two values, then count them again | O(n) | O(1) |

## Brute force

```java
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (ans.size() == 0 || ans.get(0) != nums[i]) {
                int count = 0;
                for (int j = 0; j < n; j++) {
                    if (nums[j] == nums[i]) {
                        count++;
                    }
                }
                if (count > n / 3) {
                    ans.add(nums[i]);
                }
            }
            if (ans.size() == 2) break;
        }
        return ans;
    }
}
```

## HashMap count

```java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        int threshold = (n / 3) + 1;
        List<Integer> ans = new ArrayList<>();
        Map<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            int count = map.getOrDefault(num, 0) + 1;
            map.put(num, count);

            if (count == threshold) {
                ans.add(num);
            }
            if (ans.size() == 2) break;
        }
        return ans;
    }
}
```

## Boyer-Moore with two candidates

```java
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        int count1 = 0, count2 = 0;
        int cand1 = Integer.MIN_VALUE, cand2 = Integer.MIN_VALUE;

        // Pass 1: Find potential candidates
        for (int num : nums) {
            if (count1 == 0 && num != cand2) {
                cand1 = num;
                count1 = 1;
            } else if (count2 == 0 && num != cand1) {
                cand2 = num;
                count2 = 1;
            } else if (num == cand1) {
                count1++;
            } else if (num == cand2) {
                count2++;
            } else {
                count1--;
                count2--;
            }
        }

        // Pass 2: Verify actual frequencies
        count1 = 0;
        count2 = 0;
        for (int num : nums) {
            if (num == cand1) count1++;
            else if (num == cand2) count2++;
        }

        List<Integer> ans = new ArrayList<>();
        if (count1 > n / 3) ans.add(cand1);
        if (count2 > n / 3) ans.add(cand2);
        return ans;
    }
}
```

## Notes

- At most two values can appear more than n/3 times.
- The second count is needed, because no answer is promised.
- When you fill an empty slot, skip the value the other slot already holds.

## Revision points

1. Two candidates, two counts.
2. Match a candidate: count up.
3. No match and no empty slot: lower both counts.
4. Always verify with a second pass.

Next: [Maximum Product Subarray](../04-maximum-product-subarray/).
