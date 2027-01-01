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
    public ListNode swapPairs(ListNode head) {
       ListNode dummy = new ListNode(0);
       dummy.next = head;

      ListNode prev = dummy;

while (prev.next != null && prev.next.next != null) {

    ListNode first = prev.next;
    ListNode second = first.next;

    // Step 1: Save the next pair
        ListNode nextPair=second.next;
    // Step 2: Swap the two nodes
      first.next=nextPair;
      second.next=first;

    // Step 3: Connect previous node
      prev.next=second;

    // Step 4: Move prev forward
    prev=first;
}
return dummy.next;

    }
}