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
        ListNode before = new ListNode(0);
        ListNode after  = new ListNode(0);

        ListNode bdummy = before;
        ListNode adummy = after;

        while(head!=null){
            if(head.val < x){
                bdummy.next = head;
                bdummy = bdummy.next;
            }else{
                adummy.next = head;
                adummy = adummy.next;
            }
            head=head.next;
        }
        adummy.next = null;
        bdummy.next = after.next;
        return before.next;
    }
}