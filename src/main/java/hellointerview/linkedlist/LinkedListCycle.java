package hellointerview.linkedlist;

import java.util.HashSet;
import java.util.Set;

//@link - https://leetcode.com/problems/linked-list-cycle/description/
//      - https://www.hellointerview.com/learn/code/linked-list/linked-list-cycle
public class LinkedListCycle {
    public boolean hasCycle(ListNode head) {
        // return brute(head);
        return optimal(head);
    }

    private boolean optimal(ListNode head) {
        if (head == null) return false;

        ListNode slow = head;
        ListNode fast = head.next;

        while (fast != null && fast.next != null) {
            if (slow == fast) return true;
            slow = slow.next;
            fast = fast.next.next;
        }

        return false;
    }

    private boolean brute(ListNode head) {
        if (head == null) return false;

        Set<ListNode> st = new HashSet<>();
        while (head != null) {
            if (st.contains(head)) return true;

            st.add(head);
            head = head.next;
        }

        return false;
    }
}

class ListNode {
    int val;
    ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}