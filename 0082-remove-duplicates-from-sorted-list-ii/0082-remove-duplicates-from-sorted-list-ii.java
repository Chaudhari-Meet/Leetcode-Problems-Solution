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
    public ListNode deleteDuplicates(ListNode head) {
        ListNode res = new ListNode(0,head);
        ListNode p1 = res;
        ListNode curr = head;
        while(curr!=null){
            if(curr.next!=null && curr.val == curr.next.val){
                while(curr.next!=null && curr.val == curr.next.val){
                    curr = curr.next;
                }
                p1.next = curr.next;
            }else{
                p1=p1.next;
            }
            curr=curr.next;
        }
        return res.next;
    }
}