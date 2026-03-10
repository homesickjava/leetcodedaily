package july.daily;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Class19 {

    public static void main(String[] args) {
        ListNode n1 = new ListNode(1);
        ListNode n1_2 = new ListNode(1);
        ListNode n1_3 = new ListNode(1);
        ListNode n2 = new ListNode(2);
        ListNode n22 = new ListNode(2);
        ListNode n3 = new ListNode(3);
        ListNode n32 = new ListNode(3);
        ListNode n4 = new ListNode(4);
        ListNode n42 = new ListNode(4);
        ListNode n5 = new ListNode(5);
        ListNode n6 = new ListNode(6);
        ListNode n62 = new ListNode(6);
        ListNode n7 = new ListNode(7);
//        n1.next = n1_2;
//        n1_2.next = n1_3;
        n1_3.next = n2;
//        n2.next = n22;
//        n2.next = n3;
//        n3.next = n32;
//        n3.next = n4;
//        n4.next = n42;
//        n4.next = n5;
//        n5.next = n6;
//        n6.next = n62;
//        n62.next = n7;
        ListNode node = removeNthFromEnd(n1_3,2);
        while (node != null) {
            System.out.println(node.val);
            node = node.next;
        }
    }

    public static ListNode removeNthFromEnd(ListNode head, int n) {
        if (head != null) {
            if (n == 0) {
                return head;
            }
            ListNode cur = head;
            Stack<ListNode> stack = new Stack<>();
            while (cur != null) {
                stack.add(cur);
                cur = cur.next;
            }
            ListNode ans = head;
            ListNode node = null;
            while (!stack.isEmpty() && n > 0) {
                node = stack.pop();
                n--;
            }
            if (!stack.isEmpty()) {
                ListNode pre = stack.pop();
                pre.next = node.next;
                return head;
            } else {
                if ( node.next != null) {
                    return node.next;
                }
                return null;
            }
        }
        return null;
    }

}
