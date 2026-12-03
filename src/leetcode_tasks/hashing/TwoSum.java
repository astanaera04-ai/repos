package leetcode_tasks.hashing;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

// LeetCode 1. Two Sum (Easy)
// https://leetcode.com/problems/two-sum/
// Қосындысы target-ке тең екі элементтің индекстерін табу.
// Идея: HashMap-та бұрын көрген сандарды сақтаймыз: сан -> индекс. Уақыт O(n), жад O(n).
public class TwoSum {
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            if (seen.containsKey(need)) {
                return new int[]{seen.get(need), i};
            }
            seen.put(nums[i], i);
        }
        return new int[0];
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(twoSum(new int[]{2, 7, 11, 15}, 9))); // [0, 1]
        System.out.println(Arrays.toString(twoSum(new int[]{3, 2, 4}, 6)));      // [1, 2]
    }
}
