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
    public ListNode swapPairs(ListNode head) {
        if(head == null || head.next == null) return head;
        // Dummy node banaya taaki head swap hone par bhi starting track rahe
        ListNode dummy = new ListNode(-1);
        ListNode c = dummy;
        ListNode a = head;
        ListNode b = head.next;
        // Jab tak swap karne ke liye kam se kam 2 nodes (a aur b) bache hain

        while(a != null && b != null){
             // Step 1: Swapping links (c -> a -> b ko c -> b -> a banana hai)

            c.next = b;    // pichle node (c) ko seedha 'b' se jodo

            a.next = b.next;  // 'a' ko agle pair ke pehle node se jodo (list tootne se bachao)

            b.next = a;       // 'b' ko wapas 'a' se jodo (pair swap complete!)

             // Step 2: Agle pair ke liye pointers aage badhao

            c = a;        // Swap ke baad 'a' ab pair ka last node hai, toh 'c' ko wahan le aao
            a = a.next;        // 'a' ko agle pair ke 1st node par bhejo
            if(a != null){         // Agar agla 'a' exist karta hai, tabhi 'b' ko uske next par set karo (NullPointerException se bachne ke liye)

                b = a.next;
            }
        }
         // Dummy ke next mein hamara naya head stored hai
        return dummy.next;

    }
}