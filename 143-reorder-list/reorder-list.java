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
    public void reorderList(ListNode head) {
        if(head==null){
            return;
        }

        ListNode slow=head;
        ListNode fast=head;
        while(fast!=null && fast.next!=null){
            fast=fast.next.next;
            slow=slow.next;
        }

        ListNode second=reverse(slow.next);
        slow.next=null;
        merge(head,second);
    }
    public static ListNode reverse(ListNode head){
        ListNode prev=null;
        ListNode curr=head;
        ListNode currnext=null;
        while(curr!=null){
            currnext=curr.next;
            curr.next=prev;
            prev=curr;
            curr=currnext;
        }
        head=prev;
        return head;
    }
    public static void merge(ListNode first,ListNode second){
        while(second!=null){
            ListNode firstnext=first.next;
            ListNode secondnext=second.next;
            first.next=second;
            second.next=firstnext;
            first=firstnext;
            second=secondnext;
        }
    }
}