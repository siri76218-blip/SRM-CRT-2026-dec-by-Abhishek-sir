class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {

        if(left == right) return head;

        ListNode curr = head;
        ListNode prev = null;

        ListNode before = null;

        for(int i = 1; i < left; i++) {
            before = curr;
            curr = curr.next;
        }

        ListNode start = curr;

        for(int i = 0; i < right-left+1; i++) {

            ListNode next = curr.next;

            curr.next = prev;

            prev = curr;

            curr = next;
        }

        if(before != null) {
            before.next = prev;
        }
        else {
            head = prev;
        }

        start.next = curr;

        return head;
    }
}