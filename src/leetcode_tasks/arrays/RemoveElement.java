package leetcode_tasks.arrays;

import java.util.Arrays;

// LeetCode 27. Remove Element (Easy)
// https://leetcode.com/problems/remove-element/
// Массивтен val мәніне тең барлық элементтерді орнында өшіріп, қалғандарының санын қайтару.
// Идея: val-ға тең емес элементтерді алдыға жылжытамыз. Уақыт O(n), жад O(1).
public class RemoveElement {
    public static int removeElement(int[] nums, int val) {
        int k = 0;
        for (int num : nums) {
            if (num != val) {
                nums[k] = num;
                k++;
            }
        }
        return k;
    }

    public static void main(String[] args) {
        int[] nums = {0, 1, 2, 2, 3, 0, 4, 2};
        int k = removeElement(nums, 2);
        System.out.println(k + " " + Arrays.toString(Arrays.copyOf(nums, k))); // 5 [0, 1, 3, 0, 4]
    }
}
