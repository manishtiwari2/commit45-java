import java.util.Arrays;
import java.util.Random;

/** Largest product of a subarray. */
public class Solution {

    // 1. Every subarray, multiplied again: O(n^3) time.
    static int maxProductBrute(int[] nums) {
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

    // 2. Running product from each start: O(n^2) time.
    static int maxProductRunning(int[] nums) {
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

    // 3. Prefix and suffix: O(n) time, O(1) space.
    static int maxProduct(int[] nums) {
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

    // Run "java Solution.java" to check all three on the same random inputs.
    public static void main(String[] args) {
        check(new int[] {-2, 3, -4}, 24);
        check(new int[] {-2, 0, -1}, 0);
        check(new int[] {-7}, -7);

        Random random = new Random(45);
        int tests = 10_000;
        for (int t = 0; t < tests; t++) {
            int[] nums = new int[1 + random.nextInt(9)];
            for (int i = 0; i < nums.length; i++) {
                nums[i] = random.nextInt(11) - 5;
            }
            check(nums, maxProductBrute(nums));
        }
        System.out.println("All " + tests + " tests passed");
    }

    private static void check(int[] nums, int expected) {
        if (maxProductBrute(nums) != expected || maxProductRunning(nums) != expected
                || maxProduct(nums) != expected) {
            throw new AssertionError("Failed on " + Arrays.toString(nums));
        }
    }
}
