package leetcode_tasks.binary_search;

// LeetCode 35. Search Insert Position (Easy)
// https://leetcode.com/problems/search-insert-position/
// target-тің индексін, ал жоқ болса — оны қай жерге қою керектігін табу.
// Идея: бинарлық іздеу; цикл біткенде left — target-тен кем емес бірінші элементтің орны. Уақыт O(log n).
public class SearchInsertPosition {
    public static int searchInsert(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) return mid;
            if (nums[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return left;
    }

    public static void main(String[] args) {
        int[] nums = {1, 3, 5, 6};
        System.out.println(searchInsert(nums, 5)); // 2
        System.out.println(searchInsert(nums, 2)); // 1
        System.out.println(searchInsert(nums, 7)); // 4
    }
}
