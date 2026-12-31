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
        ListNode temp=head;
        ListNode temp1=head;
        int count=0;

        while(temp1!=null){
            count++;
            temp1=temp1.next;
        }
        if(count==n){
            return head.next;
        }
        int stepsToPrev = count - n - 1;
        ListNode prev = head;
        for (int i = 0; i < stepsToPrev; i++) {
            prev = prev.next;
        }

        prev.next = prev.next.next;
        return head;
    }
}