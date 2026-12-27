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
    public ListNode reverse(ListNode head){
        if(head == null)    return null;
        ListNode prev = null;
        ListNode current = head;

        while(current != null){
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        return prev;
    }
    public ListNode reverseKGroup(ListNode head, int k) {
        if(head == null || head.next == null || k == 1)   return head;
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode groupPrev = dummy;

        while(true){
            ListNode kth = groupPrev;

            for(int i=0; i<k && kth!=null; i++){
                kth = kth.next;
            }

            if(kth == null)    break;

            ListNode groupNext = kth.next;
            ListNode groupStart = groupPrev.next;
            kth.next = null;

            ListNode newHead = reverse(groupStart);
            groupPrev.next = newHead;
            groupStart.next = groupNext;

            groupPrev = groupStart;
        }

        return dummy.next;
    }
}
