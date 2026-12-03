package leetcode_tasks.binary_search;

// LeetCode 704. Binary Search (Easy)
// https://leetcode.com/problems/binary-search/
// Сұрыпталған массивтен target-тің индексін табу (жоқ болса -1).
// Идея: әр қадамда іздеу аралығын екіге бөлеміз. Уақыт O(log n), жад O(1).
public class BinarySearch {
    public static int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2; // (left + right) / 2 толып кетуі мүмкін
            if (nums[mid] == target) return mid;
            if (nums[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums = {-1, 0, 3, 5, 9, 12};
        System.out.println(search(nums, 9)); // 4
        System.out.println(search(nums, 2)); // -1
    }
}
