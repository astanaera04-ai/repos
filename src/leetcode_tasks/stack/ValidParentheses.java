package leetcode_tasks.stack;

import java.util.ArrayDeque;
import java.util.Deque;

// LeetCode 20. Valid Parentheses (Easy)
// https://leetcode.com/problems/valid-parentheses/
// Жақшалар ( ) [ ] { } дұрыс жабылған ба?
// Идея: ашылған жақшаны стекке саламыз, жабылғанда стектің төбесімен салыстырамыз. Уақыт O(n), жад O(n).
public class ValidParentheses {
    public static boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(') stack.push(')');
            else if (c == '[') stack.push(']');
            else if (c == '{') stack.push('}');
            else if (stack.isEmpty() || stack.pop() != c) return false;
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(isValid("()[]{}")); // true
        System.out.println(isValid("(]"));     // false
        System.out.println(isValid("([])"));   // true
    }
}
