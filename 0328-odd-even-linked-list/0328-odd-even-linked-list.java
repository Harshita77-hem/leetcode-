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
        ListNode evenhead=null;
        ListNode oddhead=null;
        ListNode eventail=null;
        ListNode oddtail=null;
        int count=1;
        while(head!=null){

            ListNode next=head.next;
            head.next=null;
            if(count%2==0){
                if(evenhead==null){
                    evenhead=head;
                    eventail=head;
                }
                else{
                    eventail.next=head;
                    eventail=eventail.next;
                }
            }
            else{
                if(oddhead==null){
                    oddhead=head;
                    oddtail=head;
                }
                else{
                    oddtail.next=head;
                    oddtail=oddtail.next;
                }
            }
            count++;
            head=next;
           
           
        }
         if(oddhead==null){
                return evenhead;
            }
            oddtail.next=evenhead;
            return oddhead;
        
    }
}