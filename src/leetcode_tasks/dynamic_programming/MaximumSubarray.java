package leetcode_tasks.dynamic_programming;

// LeetCode 53. Maximum Subarray (Medium)
// https://leetcode.com/problems/maximum-subarray/
// Қосындысы ең үлкен (бос емес) ішкі массивтің қосындысы.
// Идея: Кадане алгоритмі — алдыңғы қосынды теріс болса, жаңадан бастаймыз. Уақыт O(n), жад O(1).
public class MaximumSubarray {
    public static int maxSubArray(int[] nums) {
        int current = nums[0];
        int best = nums[0];
        for (int i = 1; i < nums.length; i++) {
            current = Math.max(nums[i], current + nums[i]);
            best = Math.max(best, current);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4})); // 6
        System.out.println(maxSubArray(new int[]{5, 4, -1, 7, 8}));                // 23
    }
}
