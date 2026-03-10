package july.daily;

import java.util.*;

public class Class82 {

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
        n1.next = n1_2;
        n1_2.next = n1_3;
        n1_3.next = n2;
        n2.next = n22;
        n22.next = n3;
        n3.next = n32;
        n32.next = n4;
        n4.next = n42;
        n42.next = n5;
        n5.next = n6;
        n6.next = n62;
        n62.next = n7;
        ListNode res = deleteDuplicates(n1);
        while (res!=null) {
            System.out.println(res.val);
            res = res.next;
        }
    }

    public static ListNode deleteDuplicates(ListNode head) {
        ListNode current = head;
        if (head != null) {
            while (head != null && head.next != null) {
                if (head.val != head.next.val) {
                    break;
                }
                head = head.next;
            }
            if (!current.equals(head)) {
                head = head.next;
            }
            if (head != null) {
                Set<Integer> set = new TreeSet<>();
                ListNode tmp = head;
                while (tmp != null) {
                    if (tmp.next != null && tmp.val == tmp.next.val) {
                        set.add(tmp.val);
                    }
                    tmp = tmp.next;
                }
                while (head != null && set.contains(head.val)) {
                    head = head.next;
                }
                if (head != null) {
                    ListNode ans = head;
                    ListNode cur = head.next;
                    ListNode pre = head.next;
                    while (cur != null) {
                        if (set.contains(cur.val)) {
                            while (cur != null && set.contains(cur.val))
                                cur = cur.next;
                        }
                        pre = cur;
                        head.next = pre;
                        head = head.next;
                        cur = cur == null ? null : cur.next;
                    }
                    return ans;
                }
                return null;
            }
            return null;
        } else {
            return null;
        }
    }

}
