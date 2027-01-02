package hellointerview.linkedlist;

//@link - https://leetcode.com/problems/swap-nodes-in-pairs/
//      - https://www.hellointerview.com/learn/code/linked-list/swap-nodes-in-pairs
public class SwapNodesInPairs {
    public ListNode swapPairs(ListNode head) {
        return revise(head);
    }

    private ListNode revise(ListNode head) {
        if (head == null) return null;
        int i = 0;
        ListNode curr = head;
        ListNode prevTail = null;
        while (curr != null) {
            ListNode first = curr;
            ListNode second = curr;
            if (first.next != null) {
                ListNode next = first.next.next;
                second = first.next;

                second.next = first;
                first.next = null;

                curr = next;

                if (i == 0) head = second;

                i += 1;
            } else curr = curr.next;

            if (prevTail != null) prevTail.next = second;

            prevTail = first;
        }

        return head;
    }
}
