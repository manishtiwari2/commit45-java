# Maximum Product Subarray (Day 1)

Find the largest product of a subarray (numbers next to each other in the array).

Example: `[-2, 3, -4]` gives `24`, because two minus signs make a plus.

Try it yourself first. Copying solutions is against the Commit45 rules, so write your own code.

Code for all three ways, with a test: [Solution.java](Solution.java). Run it with `java Solution.java`.

## Approach

| Way | Idea | Time | Extra space |
|---|---|---|---|
| 1. Brute force | Try every subarray and multiply it | O(n³) | O(1) |
| 2. Running product | Keep multiplying from each start point | O(n²) | O(1) |
| 3. Prefix and suffix | Multiply from both ends, restart after a zero | O(n) | O(1) |

## Brute force

```java
class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int maxProd = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int prod = 1;
                for (int k = i; k <= j; k++) {
                    prod *= nums[k];
                }
                maxProd = Math.max(maxProd, prod);
            }
        }
        return maxProd;
    }
}
```

## Running product

```java
class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int maxProd = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            int prod = 1;
            for (int j = i; j < n; j++) {
                prod *= nums[j];
                maxProd = Math.max(maxProd, prod);
            }
        }
        return maxProd;
    }
}
```

## Prefix and suffix

```java
class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int maxProd = Integer.MIN_VALUE;
        int prefix = 1;
        int suffix = 1;

        for (int i = 0; i < n; i++) {
            if (prefix == 0) prefix = 1;
            if (suffix == 0) suffix = 1;

            prefix *= nums[i];
            suffix *= nums[n - 1 - i];

            maxProd = Math.max(maxProd, Math.max(prefix, suffix));
        }
        return maxProd;
    }
}
```

## Notes

- An even count of minus numbers gives a plus product.
- With an odd count, drop one end: everything before or after one minus number. So a prefix or a suffix holds the answer.
- A zero ends the current product. Start again at 1 after it.
- `int` is safe only if every subarray product fits in it. Check the limits in the problem.

## Revision points

1. Walk from the left and from the right at the same time.
2. Reset a product to 1 when it is 0.
3. Best answer = max of prefix, suffix and the old best.
4. Zero inside the array can be the answer.
