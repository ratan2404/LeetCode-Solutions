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
    public ListNode reverseList(ListNode head) {
        if(head == null || head.next == null){
            return head;
        }
        // 3 pointer approch like
        ListNode curr = head;
        ListNode fwd = null;
        ListNode prev = null;
        while(curr != null){
            fwd = curr.next;
            // direction ulta kiya.
            curr.next = prev;
            prev = curr;
            curr = fwd;
        }
        return prev;
    }
}