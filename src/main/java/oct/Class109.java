package oct;

import common.ListNode;
import common.TreeNode;

public class Class109 {

    public TreeNode sortedListToBST(ListNode head) {
        TreeNode node = null;
        ListNode n1 = head;
        ListNode n2 = head;
        while (n2 != null) {
            n1 = n1.next;
            if (n2.next != null) {
                n2 = n2.next.next;
            } else {
                n2 = n2.next;
            }
        }
        ListNode cur = head;
        while (!cur.equals(n1)) {
            if (cur.next.equals(n1)) {

            }
        }
        node = new TreeNode((int)n1.val);

        return node;
    }

}
