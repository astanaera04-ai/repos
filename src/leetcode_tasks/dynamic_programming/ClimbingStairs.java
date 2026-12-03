package leetcode_tasks.dynamic_programming;

// LeetCode 70. Climbing Stairs (Easy)
// https://leetcode.com/problems/climbing-stairs/
// n сатылы баспалдаққа 1 немесе 2 сатыдан аттап неше жолмен шығуға болады?
// Идея: ways(n) = ways(n - 1) + ways(n - 2) — Фибоначчи сияқты. Уақыт O(n), жад O(1).
public class ClimbingStairs {
    public static int climbStairs(int n) {
        int prev = 1; // ways(0)
        int curr = 1; // ways(1)
        for (int i = 2; i <= n; i++) {
            int next = prev + curr;
            prev = curr;
            curr = next;
        }
        return curr;
    }

    public static void main(String[] args) {
        System.out.println(climbStairs(2)); // 2
        System.out.println(climbStairs(3)); // 3
        System.out.println(climbStairs(5)); // 8
    }
}
