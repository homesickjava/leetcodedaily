package oct;

import common.ListNode;

public class Class21 {

    public static void main(String[] args) {
        ListNode n1 = new ListNode(1, new ListNode(2, new ListNode(4)));
        ListNode n2 = new ListNode(1, new ListNode(3, new ListNode(4)));
        ListNode ans = mergeTwoLists(n1, n2);
        System.out.println(ans.val);
    }

    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if (list1 == null) {
            return list2;
        }
        if (list2 == null) {
            return list1;
        }
        int a = (int)list1.val;
        int b = (int)list2.val;
        ListNode head = null;
        if (a <= b) {
            head = new ListNode(a);
            list1 = list1.next;
        } else {
            head = new ListNode(b);
            list2 = list2.next;
        }
        ListNode ans = head;
        while (list1 != null || list2 != null) {
            if (list1 == null) {
                head.next = list2;
                break;
            }
            if (list2 == null) {
                head.next = list1;
                break;
            }
            a = (int)list1.val;
            b = (int)list2.val;
            if (a <= b) {
                head.next = new ListNode(a);
                list1 = list1.next;
            } else {
                head.next = new ListNode(b);
                list2 = list2.next;
            }
            head = head.next;
        }
        return ans;
    }

}
