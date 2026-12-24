/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */      /**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) {
 *         this.val = val;
 *         this.next = next;
 *     }
 * }
 */

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) {
 *         this.val = val;
 *         this.next = next;
 *     }
 * }
 */

class Solution {
    public ListNode removeElements(ListNode head, int val) {

        // Create a dummy node before the head
        ListNode dummy = new ListNode(0);

        dummy.next = head;

        // Use current to traverse the linked list
        ListNode current = dummy;

        // Traverse until the end of the list
        while (current.next != null) {

            // If the next node contains the target value
            if (current.next.val == val) {

                // Remove the node by changing the link
                current.next = current.next.next;
            }

            // Move to the next node only if it was not deleted
            else {
                current = current.next;
            }
        }

        // Return the updated head
        return dummy.next;
    }
}