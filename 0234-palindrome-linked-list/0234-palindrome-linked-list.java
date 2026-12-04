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
    public boolean isPalindrome(ListNode head) {
        Deque<Integer> queue = new ArrayDeque<>();
        while(head!=null){
            queue.offerFirst(head.val);
            head=head.next;
        }
        while(!queue.isEmpty()){
            if(queue.size() == 1){return true;}
            if(queue.pollFirst() != queue.pollLast()){
                return false;
            }
        }
        return true;
    }
}