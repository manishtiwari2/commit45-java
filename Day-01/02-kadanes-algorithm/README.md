# Kadane's Algorithm (Day 1)

Find the largest sum of a subarray (numbers next to each other in the array).

Example: `[-2, 1, -3, 4, -1, 2, 1, -5, 4]` gives `6`, from `[4, -1, 2, 1]`.

Try it yourself first. Copying solutions is against the Commit45 rules, so write your own code.

Code for all three ways, with a test: [Solution.java](Solution.java). Run it with `java Solution.java`.

## Approach

| Way | Idea | Time | Extra space |
|---|---|---|---|
| 1. Brute force | Try every subarray and add it up | O(n³) | O(1) |
| 2. Running sum | Keep adding from each start point | O(n²) | O(1) |
| 3. Kadane | Drop the running sum when it goes below 0 | O(n) | O(1) |

## Brute force

```java
class Solution {
    public int maxSubArray(int[] nums) {
        int n = nums.length;
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int sum = 0;
                for (int k = i; k <= j; k++) {
                    sum += nums[k];
                }
                maxSum = Math.max(maxSum, sum);
            }
        }
        return maxSum;
    }
}
```

## Running sum

```java
class Solution {
    public int maxSubArray(int[] nums) {
        int n = nums.length;
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = i; j < n; j++) {
                sum += nums[j];
                maxSum = Math.max(maxSum, sum);
            }
        }
        return maxSum;
    }
}
```

## Kadane's Algorithm

```java
class Solution {
    public int maxSubArray(int[] nums) {
        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;

        for (int num : nums) {
            currSum += num;
            maxSum = Math.max(maxSum, currSum);
            
            if (currSum < 0) {
                currSum = 0;
            }
        }
        return maxSum;
    }
}
```

## Notes

- A negative running sum only makes the next subarray smaller. Drop it.
- All numbers can be negative. Then the answer is the largest single number, not 0.
- So update the best answer before you reset the running sum to 0.

## Revision points

1. Add the number to the running sum.
2. Update the best answer.
3. Running sum below 0? Set it to 0.
4. Start the best answer at `Integer.MIN_VALUE`, not 0.

Next: [Majority Element II](../03-majority-element-ii/).
