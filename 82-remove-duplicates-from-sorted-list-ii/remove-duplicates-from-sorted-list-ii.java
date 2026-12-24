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
        ListNode dummy = new ListNode(0);
        dummy.next=head;
        ListNode pre = dummy;
        ListNode cur = head;
        while(cur!=null){ 
            if(cur.next!=null &&  cur.val==cur.next.val){
                int dup = cur.val;
                while(cur!=null && cur.val==dup) cur=cur.next;
                pre.next=cur;
            }
            else{
                pre=cur;
                cur=cur.next;
            }
        }
        return dummy.next;
    }
}