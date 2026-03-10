package oct;

import common.ListNode;

public class Class2095 {

    public static void main(String[] args) {
//        ListNode head = new ListNode(1, new ListNode(3, new ListNode(4, new ListNode(7, new ListNode(1, new ListNode(2, new ListNode(6)))))));
        ListNode head = new ListNode(1);
        ListNode cur = deleteMiddle(head);
        System.out.println(cur.val);
    }

    public static ListNode deleteMiddle(ListNode head) {
        if (head == null || head.next == null) {
            return null;
        }
        ListNode f = head;
        ListNode s = head;
        while (f != null && f.next != null) {
            if (f.next.next != null) {
                f = f.next.next;
            } else {
                f = f.next;
            }
            s = s.next;
        }
        ListNode cur = head;
        while (cur != null && cur.next != null) {
            if (cur.next == s) {
                cur.next = cur.next.next;
            }
            cur = cur.next;
        }
        return head;
    }


}
