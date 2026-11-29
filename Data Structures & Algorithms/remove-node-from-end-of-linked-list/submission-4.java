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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode future = head;
        while (n > 0) {
            future = future.next;
            n--;
        }
        if (future == null) {
            return head.next;
        }
        ListNode prev = head;
        while (future.next != null) {
            future = future.next;
            prev = prev.next;
        }
        
        ListNode prevNext = prev.next.next;
        prev.next = prevNext;
        return head;


        
    }
}
