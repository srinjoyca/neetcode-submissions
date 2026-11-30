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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode solution = new ListNode(0);
        ListNode returnVal = solution;
        //because it is stored in reverse order, you can just add first node then next etc...
        int carry = 0;
        while (l1 != null && l2 != null) {
            ListNode solutionNext = new ListNode(0);

            int num = l1.val+l2.val+carry;
            if (num > 9) {
                //then solution.val stays 0; and you have to carry over the one for the next addition
                carry = 1;
                num = num%10;
            } else carry = 0; 
            solutionNext.val = num;
            solution.next = solutionNext;
            solution = solution.next;
            l1 = l1.next;
            l2 = l2.next;
        }
        while (l1 != null) {
            ListNode solutionNode = new ListNode(0);
            solution.next = solutionNode;
            int temp = l1.val+carry;
            if (temp > 9) {
                temp = temp%10;
                carry = 1;
            } else carry = 0;
            solutionNode.val = temp;
            solution = solution.next;
            l1 = l1.next;
        }
        while (l2 != null) {
            ListNode solutionNode = new ListNode(0);
            solution.next = solutionNode;
            int temp = l2.val+carry;
            if (temp > 9) {
                temp = temp%10;
                carry = 1;

            } else carry = 0;
            solutionNode.val = temp;
            solution = solution.next;
            l2 = l2.next;
        }

        if (carry > 0) {
            ListNode solutionNode = new ListNode(carry);
            solution.next = solutionNode;
        } 
        return returnVal.next;
   
    }
}