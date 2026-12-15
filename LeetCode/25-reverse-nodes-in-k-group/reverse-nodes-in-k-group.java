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
    public ListNode reverseKGroup(ListNode head, int k) {
        if(k<=1 || head==null)
        {
            return head;
        }
        ListNode current=head;
        ListNode prevGroup=null;
        int length=getLength(head);
        while(length>=k)
        {
            ListNode groupStart=current;
            ListNode prev=null;

            for(int i=0;i<k;i++)
            {
                ListNode next=current.next;
                current.next=prev;
                prev=current;
                current=next;
            }
            if(prevGroup==null)
            {
                head=prev;
            }else
            {
                prevGroup.next=prev;
            }
            groupStart.next=current;
            prevGroup=groupStart;
            length-=k;
        }
        return head;
    }
    private int getLength(ListNode head)
    {
        int count=0;
        while(head!=null)
        {
            count++;
            head=head.next;
        }
        return count;
    }
}