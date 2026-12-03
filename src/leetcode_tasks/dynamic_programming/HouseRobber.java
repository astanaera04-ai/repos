package leetcode_tasks.dynamic_programming;

// LeetCode 198. House Robber (Medium)
// https://leetcode.com/problems/house-robber/
// Көрші екі үйді қатар тонауға болмайды. Ең көп қанша ақша алуға болады?
// Идея: best(i) = max(best(i - 1), best(i - 2) + nums[i]). Уақыт O(n), жад O(1).
public class HouseRobber {
    public static int rob(int[] nums) {
        int prev = 0; // best(i - 2)
        int curr = 0; // best(i - 1)
        for (int money : nums) {
            int next = Math.max(curr, prev + money);
            prev = curr;
            curr = next;
        }
        return curr;
    }

    public static void main(String[] args) {
        System.out.println(rob(new int[]{1, 2, 3, 1}));    // 4
        System.out.println(rob(new int[]{2, 7, 9, 3, 1})); // 12
    }
}
