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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head.next == null)   return null;

        ListNode current = head;
        int size = 0;
        while(current != null){
            size++;
            current = current.next;
        }

        if(size == n)   return head.next;

        int idxToSearch = size - n - 1;
        ListNode ptr = head;
        int i = 0;

        while(i < idxToSearch){
            ptr = ptr.next;
            i++;
        }

        ptr.next = ptr.next.next;

        return head;
    }
}
