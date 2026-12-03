package leetcode_tasks.linked_list;

// LeetCode 21. Merge Two Sorted Lists (Easy)
// https://leetcode.com/problems/merge-two-sorted-lists/
// Екі сұрыпталған тізімді бір сұрыпталған тізімге біріктіру.
// Идея: dummy түйін және әр қадамда кішісін тіркейміз. Уақыт O(n + m), жад O(1).
public class MergeTwoSortedLists {
    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                tail.next = list1;
                list1 = list1.next;
            } else {
                tail.next = list2;
                list2 = list2.next;
            }
            tail = tail.next;
        }
        tail.next = (list1 != null) ? list1 : list2;
        return dummy.next;
    }

    public static void main(String[] args) {
        ListNode merged = mergeTwoLists(ListNode.of(1, 2, 4), ListNode.of(1, 3, 4));
        System.out.println(ListNode.toString(merged)); // [1, 1, 2, 3, 4, 4]
    }
}
