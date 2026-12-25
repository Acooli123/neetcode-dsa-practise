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
    public ListNode findMiddle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    public ListNode reverse(ListNode head) {
        if(head == null)    return null;

        ListNode current = head;
        ListNode prev = null;

        while(current != null){
            ListNode nextNode = current.next;
            current.next = prev;
            prev = current;
            current = nextNode;
        }

        return prev;
    }

    public void reorderList(ListNode head) {
        ListNode mid = findMiddle(head);
        ListNode h1 = head;
        ListNode h2 = mid.next;
        mid.next = null;
        h2 = reverse(h2);

        while(h1 != null && h2 != null){
            ListNode next1 = h1.next;
            ListNode next2 = h2.next;

            h1.next = h2;
            h2.next = next1;

            h1 = next1;
            h2 = next2;
        }
    }
}
