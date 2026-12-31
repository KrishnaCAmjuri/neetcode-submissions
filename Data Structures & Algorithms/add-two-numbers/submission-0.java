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
         int currentCarry = 0;
        ListNode l3Dummy = new ListNode(-1, null);
        ListNode currentTail = l3Dummy;
        while (l1 != null || l2 != null) {
            int valueAtL1 = 0;
            int valueAtL2 = 0;
            if (l1 != null) {
                valueAtL1 = l1.val;
                l1 = l1.next;
            }
            if (l2 != null) {
                valueAtL2 = l2.val;
                l2 = l2.next;
            }
            int sum = valueAtL1 + valueAtL2 + currentCarry;
            int valueAtL3 = sum % 10;
            currentCarry = sum / 10;
            currentTail.next = new ListNode(valueAtL3, null);
            currentTail = currentTail.next;
        }
        if (currentCarry > 0) {
            currentTail.next = new ListNode(currentCarry, null);
        }
        return l3Dummy.next;
    }
}
