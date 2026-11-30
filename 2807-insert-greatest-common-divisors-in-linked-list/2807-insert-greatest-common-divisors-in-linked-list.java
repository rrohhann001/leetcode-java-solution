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
    public ListNode insertGreatestCommonDivisors(ListNode head) {
        ListNode t1=head;
        ListNode t2=head.next;
        while(t2!=null){
            int dividend=t1.val;
            int divisor=t2.val;
            while(divisor!=0){
                int temp=dividend%divisor;
                dividend=divisor;
                divisor=temp;
            }
            ListNode newNode=new ListNode(dividend);
            t1.next=newNode;
            newNode.next=t2;
            t1=t2;
            t2=t2.next;
        }
        return head;
        
    }
}