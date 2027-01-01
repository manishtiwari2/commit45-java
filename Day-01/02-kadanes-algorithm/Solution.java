import java.util.Arrays;
import java.util.Random;

/** Largest sum of a subarray. */
public class Solution {

    // 1. Every subarray, summed again: O(n^3) time.
    static int maxSubArrayBrute(int[] nums) {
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

    // 2. Running sum from each start: O(n^2) time.
    static int maxSubArrayRunning(int[] nums) {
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

    // 3. Kadane: O(n) time, O(1) space.
    static int maxSubArray(int[] nums) {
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

    // Run "java Solution.java" to check all three on the same random inputs.
    public static void main(String[] args) {
        check(new int[] {-2, 1, -3, 4, -1, 2, 1, -5, 4}, 6);
        check(new int[] {-3, -1, -2}, -1);

        Random random = new Random(45);
        int tests = 10_000;
        for (int t = 0; t < tests; t++) {
            int[] nums = new int[1 + random.nextInt(40)];
            for (int i = 0; i < nums.length; i++) {
                nums[i] = random.nextInt(41) - 20;
            }
            check(nums, maxSubArrayBrute(nums));
        }
        System.out.println("All " + tests + " tests passed");
    }

    private static void check(int[] nums, int expected) {
        if (maxSubArrayBrute(nums) != expected || maxSubArrayRunning(nums) != expected
                || maxSubArray(nums) != expected) {
            throw new AssertionError("Failed on " + Arrays.toString(nums));
        }
    }
}
