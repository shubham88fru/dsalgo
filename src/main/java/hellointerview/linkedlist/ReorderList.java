package hellointerview.linkedlist;

//@link - https://leetcode.com/problems/reorder-list/
//      - https://www.hellointerview.com/learn/code/linked-list/reorder-list
public class ReorderList {
    public void reorderList(ListNode head) {
        optimal(head);
    }

    private void optimal(ListNode head) {
        if (head == null) return;

        ListNode left = head;
        merge(left, reverse(half(head)));
    }

    private void merge(ListNode left, ListNode right) {
        if (left == null) return ;
        if (right == null) return ;

        ListNode curr = left;
        ListNode next = right;

        while (curr != null && next != null) {
            ListNode temp = curr.next;
            curr.next = next;
            curr = next;
            next = temp;
        }
    }

    private ListNode reverse(ListNode head) {
        if (head == null) return null;

        ListNode prev = null;
        ListNode curr = head;
        ListNode next = head;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }

    private ListNode half(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode right = slow.next;
        slow.next = null;

        return right;
    }
}
