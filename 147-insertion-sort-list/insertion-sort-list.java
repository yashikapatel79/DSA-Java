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
    public ListNode insertionSortList(ListNode head) {
        ListNode temp=head;
        ArrayList<Integer> lst=new ArrayList<>();
        while(temp!=null){
            lst.add(temp.val);
            temp=temp.next;
        }
        Collections.sort(lst);
        temp=head;
        for(int x:lst){
            temp.val=x;
            temp=temp.next;
        }
        return head;
    }
}