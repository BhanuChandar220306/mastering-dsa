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
    public ListNode partition(ListNode head, int x) {
        if(head==null || head.next==null)return head;
        ListNode smallDummy=new ListNode();
        ListNode largeDummy=new ListNode();

        ListNode small=smallDummy;
        ListNode large=largeDummy;

        while(head!=null)
        {
            if(head.val<x)
            {
                small.next=head;
                small=small.next;
            }else{
                large.next=head;
                large=large.next;
            }
            head=head.next;
        }
        large.next=null;
        small.next=largeDummy.next;
        return smallDummy.next;
    }
}