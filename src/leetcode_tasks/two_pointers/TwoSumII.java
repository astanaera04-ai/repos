package leetcode_tasks.two_pointers;

import java.util.Arrays;

// LeetCode 167. Two Sum II - Input Array Is Sorted (Medium)
// https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/
// Сұрыпталған массивтен қосындысы target болатын екі санның индекстерін табу (1-ден бастап).
// Идея: қосынды аз болса сол жақты оңға, көп болса оң жақты солға жылжытамыз. Уақыт O(n), жад O(1).
public class TwoSumII {
    public static int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;
        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum == target) {
                return new int[]{left + 1, right + 1};
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return new int[0];
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(twoSum(new int[]{2, 7, 11, 15}, 9))); // [1, 2]
        System.out.println(Arrays.toString(twoSum(new int[]{2, 3, 4}, 6)));      // [1, 3]
    }
}
