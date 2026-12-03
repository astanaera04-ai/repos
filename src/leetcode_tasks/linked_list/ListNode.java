package leetcode_tasks.linked_list;

// LeetCode-тағы байланысқан тізімнің түйіні + тексеруге арналған көмекші әдістер.
public class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
    }

    // Массивтен тізім жасау: {1, 2, 3} -> 1 -> 2 -> 3
    static ListNode of(int... values) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for (int v : values) {
            tail.next = new ListNode(v);
            tail = tail.next;
        }
        return dummy.next;
    }

    static String toString(ListNode head) {
        StringBuilder sb = new StringBuilder("[");
        for (ListNode node = head; node != null; node = node.next) {
            sb.append(node.val);
            if (node.next != null) sb.append(", ");
        }
        return sb.append("]").toString();
    }
}
