class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        if(head==null || k<0){
            return head;
        }

        ListNode temp=head;
        for(int i=0;i<k-1;i++){
            if(temp.next==null) return head;
            temp=temp.next;
        }
        ListNode nexthead=temp.next;
        temp.next=null;

        ListNode newhead=reverse(head); 
        head.next=reverseKGroup(nexthead,k);

        return newhead;
    }
    public ListNode reverse(ListNode head){
       ListNode prev=null;
       ListNode curr=head;
       ListNode currnext=null;
       while(curr!=null){
            currnext=curr.next;
            curr.next=prev;
            prev=curr;
            curr=currnext;
       }
       return prev;
    }
}