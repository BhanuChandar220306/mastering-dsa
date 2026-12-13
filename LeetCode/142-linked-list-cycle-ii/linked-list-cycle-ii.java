/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */

public class Solution {

    public ListNode detectCycle(ListNode head) {

        int length = 0;

        ListNode fast = head;
        ListNode slow = head;

        // Step 1: Detect whether a cycle exists
        while (fast != null && fast.next != null) {

            fast = fast.next.next;
            slow = slow.next;

            if (fast == slow) {
                length = lengthCycle(slow);
                break;
            }
        }

        // Step 2: No cycle
        if (length == 0) {
            return null;
        }

        // Step 3: Move slow pointer by cycle length
        ListNode f = head;
        ListNode s = head;

        while (length > 0) {
            s = s.next;
            length--;
        }

        // Step 4: Find cycle starting node
        while (f != s) {
            f = f.next;
            s = s.next;
        }

        return s;
    }

    // Calculate cycle length
    public int lengthCycle(ListNode slow) {

        int count = 1;
        ListNode temp = slow.next;

        while (temp != slow) {
            count++;
            temp = temp.next;
        }

        return count;
    }
}
