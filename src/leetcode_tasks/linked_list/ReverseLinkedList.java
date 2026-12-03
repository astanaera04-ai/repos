package leetcode_tasks.linked_list;

// LeetCode 206. Reverse Linked List (Easy)
// https://leetcode.com/problems/reverse-linked-list/
// Байланысқан тізімді кері аудару.
// Идея: әр түйіннің next сілтемесін алдыңғы түйінге бұрамыз. Уақыт O(n), жад O(1).
public class ReverseLinkedList {
    public static ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode current = head;
        while (current != null) {
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        return prev;
    }

    public static void main(String[] args) {
        ListNode head = ListNode.of(1, 2, 3, 4, 5);
        System.out.println(ListNode.toString(reverseList(head))); // [5, 4, 3, 2, 1]
    }
}
