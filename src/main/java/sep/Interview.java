package sep;

import java.util.ArrayList;
import java.util.List;

public class Interview {

    public static void main(String[] args) {
        ListNode n1 = new ListNode(1);
        ListNode n2 = new ListNode(2);
        ListNode n3 = new ListNode(3);
        ListNode n4 = new ListNode(4);
        ListNode n5 = new ListNode(5);
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;
        ListNode node = removeNthFromEnd(n1, 2);
        System.out.println(node.val);
    }

    public static ListNode removeNthFromEnd (ListNode head, int n) {
        if(head == null) {
            return null;
        }
        // write code here
        ListNode revertHead = reverse(head);
        ListNode cur = revertHead;
        int k = 0;
        while(revertHead != null) {
            if(revertHead.next != null && k == n - 1) {
                revertHead.next = revertHead.next.next;
                revertHead = revertHead.next.next;
            }
            revertHead = revertHead.next;
            k++;
        }
        return reverse(cur);
    }


    public static ListNode reverse(ListNode node) {
        List<ListNode> list = new ArrayList<>();
        ListNode cur = node;
        list.add(node);
        while(node != null && node.next != null) {
            ListNode next = node.next;
            list.add(next);
            node = next;
        }
        ListNode head = list.get(list.size() - 1);
        ListNode curNode = head;
        for(int i = list.size() - 2; i >= 0 && head != null; i-- ) {
            head.next = list.get(i);
            head = head.next;
        }
        head.next = null;
        return curNode;
    }

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
    }

}
