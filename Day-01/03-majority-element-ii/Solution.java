import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

/** All values that appear more than n/3 times. */
public class Solution {

    // 1. Count each value with a loop: O(n^2) time.
    static List<Integer> majorityByBruteForce(int[] nums) {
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

    // 2. HashMap count: O(n) time on average, O(n) space.
    static List<Integer> majorityByMap(int[] nums) {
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

    // 3. Boyer-Moore with two candidates: O(n) time, O(1) space.
    static List<Integer> majorityElement(int[] nums) {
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

    // Run "java Solution.java" to check all three on the same random inputs.
    public static void main(String[] args) {
        Random random = new Random(45);
        int[] values = {-3, -1, 0, 1, 2, Integer.MIN_VALUE, Integer.MAX_VALUE};
        int tests = 10_000;

        check(new int[] {1, 1, 1, 3, 3, 2, 2, 2});
        for (int t = 0; t < tests; t++) {
            int[] nums = new int[1 + random.nextInt(30)];
            int range = 1 + random.nextInt(values.length);
            for (int i = 0; i < nums.length; i++) {
                nums[i] = values[random.nextInt(range)];
            }
            check(nums);
        }
        System.out.println("All " + tests + " tests passed");
    }

    private static void check(int[] nums) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int num : nums) {
            count.merge(num, 1, Integer::sum);
        }
        Set<Integer> expected = new HashSet<>();
        count.forEach((value, times) -> {
            if (times > nums.length / 3) {
                expected.add(value);
            }
        });

        for (List<Integer> answer : List.of(
                majorityByBruteForce(nums), majorityByMap(nums), majorityElement(nums))) {
            if (answer.size() != expected.size() || !new HashSet<>(answer).equals(expected)) {
                throw new AssertionError("Failed on " + Arrays.toString(nums) + " got " + answer);
            }
        }
    }
}
