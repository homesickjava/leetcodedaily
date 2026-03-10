package july.daily;

import java.util.Set;
import java.util.Stack;
import java.util.TreeSet;

public class Class1171 {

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
        ListNode n_3 = new ListNode(-3);
        n2.next = n3;
//        n2.next = n22;
        n3.next = n_3;
        ListNode n_4 = new ListNode(-4);
        ListNode n_2 = new ListNode(-2);
        ListNode n_5 = new ListNode(-5);
        n_3.next = n_2;
//        n3.next = n32;
//        n3.next = n4;
//        n4.next = n42;
//        n4.next = n5;
//        n5.next = n_3;
//        n_3.next = n_4;
//        n_4.next = n1;
//        n1.next = n6;
//        n6.next = n_2;
//        n_2.next = n_5;

        ListNode node = removeZeroSumSublists(n1_3);
        while (node != null) {
            System.out.println(node.val);
            node = node.next;
        }
    }


    public static ListNode removeZeroSumSublists(ListNode head) {
        if (head != null) {
            int sum = 0;
            ListNode cur = head;
            Set<Integer> set = new TreeSet<>();
            Stack<ListNode> stack = new Stack<>();
            while (cur != null) {
                int n = cur.val;
                sum += n;
                if (sum == 0 || set.contains(sum)){
                    ListNode lastnode = stack.pop();
                    n += lastnode.val;
                    set.remove(lastnode.val);
                    while (!stack.isEmpty() && n != 0) {
                        lastnode = stack.pop();
                        set.remove(lastnode.val);
                        n += lastnode.val;
                    }
                    if (!stack.isEmpty()) {
                        ListNode pre = stack.peek();
                        pre.next = cur.next;
                    } else {
                        if (sum == 0) {
                            head = cur.next;
                        }
                    }
                } else {
                    set.add(n);
                    stack.add(cur);
                }
                cur = cur.next;
                if (cur == null && sum != 0)
                    break;
            }
            return head;
        }
        return null;
    }

}
