package leetcode_tasks.binary_search;

// LeetCode 33. Search in Rotated Sorted Array (Medium)
// https://leetcode.com/problems/search-in-rotated-sorted-array/
// Бұрылған (rotated) сұрыпталған массивтен target-ті O(log n) уақытта табу.
// Идея: mid-тің бір жағы әрқашан сұрыпталған. Соны тауып, target сол жақта ма — тексереміз.
public class SearchInRotatedSortedArray {
    public static int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) return mid;
            if (nums[left] <= nums[mid]) { // сол жақ сұрыпталған
                if (nums[left] <= target && target < nums[mid]) right = mid - 1;
                else left = mid + 1;
            } else {                       // оң жақ сұрыпталған
                if (nums[mid] < target && target <= nums[right]) left = mid + 1;
                else right = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        System.out.println(search(nums, 0)); // 4
        System.out.println(search(nums, 3)); // -1
    }
}
