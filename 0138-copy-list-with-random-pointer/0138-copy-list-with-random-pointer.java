/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
       
       if(head==null){
        return null;
       }
       Node temp=head;
       while(temp!=null){
        Node copy=new Node(temp.val);
        
        Node nextele=temp.next;
        copy.next=nextele;
        temp.next=copy;
        temp=nextele;
       }
       temp=head;
       while(temp!=null){
        Node copynode=temp.next;
        if(temp.random!=null){
            copynode.random=temp.random.next;


        }
        else{
            copynode.random=null;
        }
        temp=temp.next.next;
       }
       temp=head;
       Node dummyn=new Node(-1);
       Node res=dummyn;
       while(temp!=null){
        res.next=temp.next;
        res=res.next;
        temp.next=temp.next.next;
        temp=temp.next;
        
        
        
        
        
        

        
       }
       return dummyn.next;
        
    }
}