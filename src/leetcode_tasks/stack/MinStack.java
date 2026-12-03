package leetcode_tasks.stack;

import java.util.ArrayDeque;
import java.util.Deque;

// LeetCode 155. Min Stack (Medium)
// https://leetcode.com/problems/min-stack/
// push, pop, top және getMin амалдарының бәрі O(1) уақытта орындалатын стек.
// Идея: екінші стекте әр деңгейдегі ағымдағы минимумды сақтаймыз.
public class MinStack {
    private final Deque<Integer> stack = new ArrayDeque<>();
    private final Deque<Integer> mins = new ArrayDeque<>();

    public void push(int val) {
        stack.push(val);
        mins.push(mins.isEmpty() ? val : Math.min(val, mins.peek()));
    }

    public void pop() {
        stack.pop();
        mins.pop();
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return mins.peek();
    }

    public static void main(String[] args) {
        MinStack minStack = new MinStack();
        minStack.push(-2);
        minStack.push(0);
        minStack.push(-3);
        System.out.println(minStack.getMin()); // -3
        minStack.pop();
        System.out.println(minStack.top());    // 0
        System.out.println(minStack.getMin()); // -2
    }
}
