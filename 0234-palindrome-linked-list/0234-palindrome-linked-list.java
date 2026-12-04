class Solution {
    public ListNode reverse(ListNode head){
       //2.    fir reverse kiya hai
        ListNode curr = head;
        ListNode fwd = null;
        ListNode prev = null;
        while(curr != null){
            fwd = curr.next;
            curr.next = prev;
            prev = curr;
            curr = fwd;
        } 
        return prev;
    }
    public boolean isPalindrome(ListNode head) {
        // 1.  sabse pahle do hisse me toda 
        ListNode slow = head;
        ListNode fast = head;
        while(fast.next != null && fast.next.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode head2 = slow.next;
        slow.next = null;
        // reverse ko call kiya hai yaha
        head2 = reverse(head2);


        // 3..  fir compare kiya hai value
        ListNode i = head;
        ListNode j = head2;
        while(j != null){
            if( i.val != j.val) return false;
            i = i.next;
            j = j.next;
        }
        return true;

    }
}