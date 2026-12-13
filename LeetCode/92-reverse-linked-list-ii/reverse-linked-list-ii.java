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
    public ListNode reverseBetween(ListNode head, int left, int right) {

        if (left == right) return head;

        ListNode prev = null;

        if (left > 1) {
            prev = get(head, left - 1);
        }

        ListNode start = get(head, left);
        ListNode end = get(head, right);
        ListNode after = end.next;

        ListNode curr = start;
        ListNode p = after;

        while (curr != after) {
            ListNode next = curr.next;

            curr.next = p;
            p = curr;
            curr = next;
        }

        if (prev == null) {
            return p;
        }

        prev.next = p;

        return head;
    }

    public static ListNode get(ListNode temp, int index) {
        int idx = 1;

        while (temp != null) {
            if (idx == index) return temp;

            temp = temp.next;
            idx++;
        }

        return null;
    }
}