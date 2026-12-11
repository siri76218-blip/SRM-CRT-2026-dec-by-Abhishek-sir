class Solution {
    public ListNode deleteMiddle(ListNode head) {
        if(head==null || head.next==null){
            return null;
        }

        ListNode fast=head;
        ListNode slow=head;
        ListNode curr=null;

        while(fast!=null && fast.next!=null){
            curr=slow;
            fast=fast.next.next;
            slow=slow.next;
        }

        curr.next=slow.next;
        return head;
    }
}