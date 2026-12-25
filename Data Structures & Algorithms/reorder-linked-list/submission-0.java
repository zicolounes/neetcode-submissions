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
    public void reorderList(ListNode head) {
        ArrayList<Integer> list = new ArrayList<>();
        ListNode node = head;

        while(node != null){
            list.add(node.val);
            node = node.next;
        }


    int i = 1;
    while(list.size()!= 0){
    if(i % 2 == 1){
        head.val = list.get(0);
        list.remove(0);
        head = head.next;
        i++;
    } else {
        head.val = list.get(list.size() -1);
        list.remove(list.size() -1);
        head = head.next;
        i++;
    }
    }




    }

    }

