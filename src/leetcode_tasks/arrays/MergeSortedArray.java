package leetcode_tasks.arrays;

import java.util.Arrays;

// LeetCode 88. Merge Sorted Array (Easy)
// https://leetcode.com/problems/merge-sorted-array/
// Екі сұрыпталған массивті nums1 ішіне біріктіру (nums1-дің соңында n бос орын бар).
// Идея: соңынан бастап толтырамыз, сонда ештеңе үстінен жазылмайды. Уақыт O(m + n), жад O(1).
public class MergeSortedArray {
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;
        int j = n - 1;
        int k = m + n - 1;
        while (j >= 0) {
            if (i >= 0 && nums1[i] > nums2[j]) {
                nums1[k--] = nums1[i--];
            } else {
                nums1[k--] = nums2[j--];
            }
        }
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 2, 3, 0, 0, 0};
        int[] nums2 = {2, 5, 6};
        merge(nums1, 3, nums2, 3);
        System.out.println(Arrays.toString(nums1)); // [1, 2, 2, 3, 5, 6]
    }
}
