class Solution {

    public int bulbSwitch(int n) {

        // If n is 0, no bulbs are ON
        if (n == 0) {
            return 0;
        }

        // Only bulbs at perfect square positions remain ON
        // because perfect squares have an odd number of divisors.

        // Calculate the square root of n
        int ans = (int) Math.sqrt(n);

        // Return the number of bulbs that remain ON
        return ans;
    }
}
        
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

