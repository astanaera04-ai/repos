package leetcode_tasks.arrays;

import java.util.Arrays;

// LeetCode 26. Remove Duplicates from Sorted Array (Easy)
// https://leetcode.com/problems/remove-duplicates-from-sorted-array/
// Sorted массивтен қайталанатын элементтерді орнында (in-place) өшіріп,
// бірегей элементтер санын қайтару.
// Идея: k — келесі бірегей элемент жазылатын орын. Уақыт O(n), жад O(1).
public class RemoveDuplicatesFromSortedArray {
    public static int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;
        int k = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[k - 1]) {
                nums[k] = nums[i];
                k++;
            }
        }
        return k;
    }

    public static void main(String[] args) {
        int[] nums = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        int k = removeDuplicates(nums);
        System.out.println(k + " " + Arrays.toString(Arrays.copyOf(nums, k))); // 5 [0, 1, 2, 3, 4]
    }
}
