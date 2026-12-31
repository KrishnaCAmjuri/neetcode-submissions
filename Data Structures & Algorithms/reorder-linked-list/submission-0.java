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
    public void reorderList(ListNode head) {
         // The below code is used to find middle of the linked list
        // In case of even number of nodes: slow = n/2 - 1; fast =  n - 1;
        // In case of odd number of nodes: slow = n/2 + 1; fast = null;
        ListNode slow = head;
        ListNode fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        // From the above, slow is middle of the linked list
        // If we split list into two equal halfs: first half starts with head and ends with slow, second half starts with slow.next

        // Reverse the second half of linked list
        ListNode secondHalf = slow.next;
        slow.next = null;
        ListNode reversedSecondHalf = null;
        while (secondHalf != null) {
            ListNode temp = secondHalf.next;
            secondHalf.next = null;
            if (reversedSecondHalf == null) {
                reversedSecondHalf = secondHalf;
            } else {
                secondHalf.next = reversedSecondHalf;
                reversedSecondHalf = secondHalf;
            }
            secondHalf = temp;
        }

        // Now that we have two halfs, with second half reversed. We can simply create the new list
        ListNode first = head;
        while (reversedSecondHalf != null) {
            ListNode tmp1 = first.next;
            ListNode tmp2 = reversedSecondHalf.next;
            first.next = reversedSecondHalf;
            reversedSecondHalf.next = tmp1;
            first = tmp1;
            reversedSecondHalf = tmp2;
        }
    }
}
