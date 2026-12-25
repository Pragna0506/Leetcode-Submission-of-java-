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
    public ListNode reverseList(ListNode head) {

        // Previous node initially points to null
        ListNode prev = null;

        // Current node starts from the head
        ListNode curr = head;

        // Traverse the entire linked list
        while (curr != null) {

            // Store the next node before changing the link
            ListNode nextNode = curr.next;

            // Reverse the current node's link
            curr.next = prev;

            // Move prev one step forward
            prev = curr;

            // Move curr one step forward
            curr = nextNode;
        }

        // Prev becomes the new head of the reversed list
        return prev;
    }
}