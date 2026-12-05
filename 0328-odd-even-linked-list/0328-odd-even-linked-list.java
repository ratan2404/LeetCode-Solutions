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
    public ListNode oddEvenList(ListNode head) {
        ListNode dummy1 = new ListNode(-1);  //Odd nodes ki list ka start
        ListNode dummy2 = new ListNode(-1);   // Even nodes ki list ka start

        ListNode t = head;
        ListNode t1 = dummy1;
        ListNode t2 = dummy2;
        while(t != null){
            // Odd node ko t1 me jodo
          t1.next = t;
          t = t.next;
          t1 = t1.next;
          t2.next = t;
          // Agar even node maujood hai tabhi t2 me jodo
          if(t != null){
            t2.next = t;
            t = t.next;
            t2 = t2.next;
          } 
        }
        t2.next = null;  // Even list ke end ko null karo taaki cycle na bane

        t1.next = dummy2.next;  // Odd list ke end ko Even list ke start se jodo
        return dummy1.next;   // Odd list ka start return karo
    }
}