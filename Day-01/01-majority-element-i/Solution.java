import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/** Majority Element: return the value that appears more than n/2 times. One always exists. */
public class Solution {

    // 1. Boyer-Moore voting: O(n) time, O(1) space.
    static int majorityElement(int[] nums) {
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

    // 2. HashMap count: O(n) time on average, O(n) space.
    static int majorityByMap(int[] nums) {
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

    // 3. Sorting: O(n log n) time. Changes the order of the array.
    static int majorityBySort(int[] nums) {
        Arrays.sort(nums);
        return nums[nums.length / 2];
    }

    // Run "java Solution.java" to check all three on the same random inputs.
    public static void main(String[] args) {
        Random random = new Random(45);
        int tests = 10_000;

        for (int t = 0; t < tests; t++) {
            int n = 1 + random.nextInt(50);
            int majority = random.nextInt(21) - 10;
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) {
                nums[i] = i <= n / 2 ? majority : random.nextInt(21) - 10;
            }
            for (int i = n - 1; i > 0; i--) {
                int j = random.nextInt(i + 1);
                int tmp = nums[i];
                nums[i] = nums[j];
                nums[j] = tmp;
            }

            int voting = majorityElement(nums.clone());
            int counting = majorityByMap(nums.clone());
            int sorting = majorityBySort(nums.clone());
            if (voting != majority || counting != majority || sorting != majority) {
                throw new AssertionError("Failed on " + Arrays.toString(nums));
            }
        }
        System.out.println("All " + tests + " tests passed");
    }
}
