/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k <= 1) {
            return head;
        }

        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode groupPrev = dummy;

        while (true) {
            // Find the k-th node from groupPrev
            ListNode kth = groupPrev;
            for (int i = 0; i < k && kth != null; i++) {
                kth = kth.next;
            }

            // Fewer than k nodes left; stop reversing
            if (kth == null) {
                break;
            }

            ListNode nextGroupHead = kth.next;
            ListNode groupStart = groupPrev.next;

            // Reverse the k nodes in-place, ending with prev pointing to kth
            ListNode prev = nextGroupHead;
            ListNode curr = groupStart;
            while (curr != nextGroupHead) {
                ListNode tempNext = curr.next;
                curr.next = prev;
                prev = curr;
                curr = tempNext;
            }

            // Reconnect the reversed group with the surrounding list
            groupPrev.next = kth;
            groupPrev = groupStart;
        }

        return dummy.next;
    }
}