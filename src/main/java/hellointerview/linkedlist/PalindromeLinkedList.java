package hellointerview.linkedlist;

//@link - https://leetcode.com/problems/palindrome-linked-list/description/
//      - https://www.hellointerview.com/learn/code/linked-list/palindrome-linked-list
public class PalindromeLinkedList {
    public boolean isPalindrome(ListNode head) {
        return optimal(head);
    }

    private boolean optimal(ListNode head) {
        ListNode slow = head;
        ListNode fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode right = reverse(slow.next);

        while (right != null && head != null) {
            if (right.val != head.val) return false;

            right = right.next;
            head = head.next;
        }

        return true;
    }

    private ListNode reverse(ListNode node) {
        ListNode prev = null;
        ListNode curr = node;
        ListNode next = node;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }
}
