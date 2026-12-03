package leetcode_tasks.two_pointers;

// LeetCode 11. Container With Most Water (Medium)
// https://leetcode.com/problems/container-with-most-water/
// Екі сызық пен ось арасына ең көп су сыятын ыдыстың көлемін табу.
// Идея: екі шеттен бастаймыз да, әр қадамда аласа сызықты ішке жылжытамыз. Уақыт O(n), жад O(1).
public class ContainerWithMostWater {
    public static int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int best = 0;
        while (left < right) {
            int area = Math.min(height[left], height[right]) * (right - left);
            best = Math.max(best, area);
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7})); // 49
        System.out.println(maxArea(new int[]{1, 1}));                      // 1
    }
}
