package leetcode_tasks.sliding_window;

// LeetCode 643. Maximum Average Subarray I (Easy)
// https://leetcode.com/problems/maximum-average-subarray-i/
// Ұзындығы k болатын ішкі массивтердің ең үлкен орташа мәні.
// Идея: тұрақты өлшемді терезе — бір элементті қосып, біреуін алып тастаймыз. Уақыт O(n), жад O(1).
public class MaximumAverageSubarray {
    public static double findMaxAverage(int[] nums, int k) {
        int sum = 0;
        for (int i = 0; i < k; i++) {
            sum += nums[i];
        }
        int best = sum;
        for (int i = k; i < nums.length; i++) {
            sum += nums[i] - nums[i - k];
            best = Math.max(best, sum);
        }
        return (double) best / k;
    }

    public static void main(String[] args) {
        System.out.println(findMaxAverage(new int[]{1, 12, -5, -6, 50, 3}, 4)); // 12.75
        System.out.println(findMaxAverage(new int[]{5}, 1));                    // 5.0
    }
}
