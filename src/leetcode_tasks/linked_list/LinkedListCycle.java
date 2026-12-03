package leetcode_tasks.linked_list;

// LeetCode 141. Linked List Cycle (Easy)
// https://leetcode.com/problems/linked-list-cycle/
// Тізімде цикл бар ма?
// Идея: Флойд алгоритмі — баяу (1 қадам) және жылдам (2 қадам) көрсеткіштер кездессе, цикл бар.
// Уақыт O(n), жад O(1).
public class LinkedListCycle {
    public static boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        ListNode head = ListNode.of(3, 2, 0, -4);
        System.out.println(hasCycle(head)); // false
        head.next.next.next.next = head.next; // -4 -> 2: цикл жасаймыз
        System.out.println(hasCycle(head)); // true
    }
}
