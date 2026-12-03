package leetcode_tasks.stack;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

// LeetCode 739. Daily Temperatures (Medium)
// https://leetcode.com/problems/daily-temperatures/
// Әр күн үшін: жылырақ күн келгенше неше күн күту керек (болмаса 0).
// Идея: монотонды стек — температурасы кемитін күндердің индекстерін сақтаймыз. Уақыт O(n), жад O(n).
public class DailyTemperatures {
    public static int[] dailyTemperatures(int[] temperatures) {
        int[] answer = new int[temperatures.length];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < temperatures.length; i++) {
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int day = stack.pop();
                answer[day] = i - day;
            }
            stack.push(i);
        }
        return answer;
    }

    public static void main(String[] args) {
        int[] temps = {73, 74, 75, 71, 69, 72, 76, 73};
        System.out.println(Arrays.toString(dailyTemperatures(temps))); // [1, 1, 4, 2, 1, 1, 0, 0]
    }
}
