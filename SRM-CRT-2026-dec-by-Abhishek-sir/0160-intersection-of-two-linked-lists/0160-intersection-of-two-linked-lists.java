/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode modiji=headA;
        ListNode rahul=headB;
        while(modiji!=rahul){
            if(modiji==null){
                modiji=headB;
            }
            else{
                modiji=modiji.next;
            }
            if(rahul==null){
                rahul=headA;
            }
            else{
                rahul=rahul.next;
            }

        }
        return modiji;
        
    }
}