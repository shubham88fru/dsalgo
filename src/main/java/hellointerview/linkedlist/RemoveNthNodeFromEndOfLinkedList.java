package hellointerview.linkedlist;

//@link - https://leetcode.com/problems/remove-nth-node-from-end-of-list/
//      - https://www.hellointerview.com/learn/code/linked-list/remove-nth-node-from-end-of-list
public class RemoveNthNodeFromEndOfLinkedList {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        return optimal(head, n);
    }

    private ListNode optimal(ListNode head, int n) {
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode prev = dummy;
        ListNode curr = head;
        ListNode fast = head;

        while (n > 1) {
            fast = fast.next;
            n -= 1;
        }

        while (fast != null && fast.next != null) {
            fast = fast.next;
            prev = curr;
            curr = curr.next;
        }

        prev.next = curr.next;
        curr.next = null;

        return dummy.next;
    }
}
