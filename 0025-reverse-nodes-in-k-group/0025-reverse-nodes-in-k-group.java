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
    public ListNode reverse(ListNode head){
        if(head==null || head.next==null){
            return head;
        }
        ListNode temp=head;
        ListNode prev=null;
        while(temp!=null){
            ListNode front=temp.next;
            temp.next=prev;
            prev=temp;
            temp=front;
        }
        return prev;

    }
    public ListNode reverseKGroup(ListNode head, int k) {
        if(head==null || k<=1){
            return head;
        }
        ListNode kth=head;
        for(int i=1;i<k && kth!=null;i++){
            kth=kth.next;
        }
        if(kth==null){
            return head;
        }
        ListNode next=kth.next;
        kth.next=null;
        ListNode newhead=reverse(head);
        head.next=reverseKGroup(next,k);
        return newhead;
        
    }
}