class Solution {
    public ListNode reverse(ListNode head){
        ListNode prev = null;
        ListNode fwd = null;
        ListNode curr = head;
        while(curr != null){
            fwd = curr.next;
            curr.next = prev;
            prev = curr;
            curr = fwd;
        }
        return prev;
    }
    public ListNode reverseBetween(ListNode head, int left, int right) {
        // esme list ko 3 part me tod ke tab solve kiya gaya hai fir bich wale ko reverse karke fir dono ke bich me jod diya gaya hai
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode temp = dummy;
        for(int i = 1; i <= left - 1; i++){
            temp = temp.next;
        }
        ListNode tail1 = temp;
        ListNode head2 = temp.next;
        for(int j = 1; j <= right - left + 1; j++){
            temp = temp.next;
        }
        ListNode tail2 = temp;
        ListNode head3 = temp.next;
        tail2.next = null;
        reverse(head2);
        tail1.next = tail2;
        head2.next = head3;
        return dummy.next;

    }
}