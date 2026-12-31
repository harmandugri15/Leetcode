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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ArrayList<Integer> arr=new ArrayList<>();
        ListNode a=list1;
        ListNode b=list2;
        while(a!=null){
            arr.add(a.val);
            a=a.next;
        }
        while(b!=null){
            arr.add(b.val);
            b=b.next;
        }
        Collections.sort(arr);

        ListNode dummy=new ListNode(0);
        ListNode curr=dummy;
        for(int i:arr){
            curr.next=new ListNode(i);
            curr=curr.next;
        }
        return dummy.next;
    }

}