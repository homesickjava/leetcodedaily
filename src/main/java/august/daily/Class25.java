package august.daily;

public class Class25 {

    public static void main(String[] args) {
        ListNode node1 = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5)))));
        ListNode ans = reverseKGroup(node1, 2);
        System.out.println(ans.val);
    }

    public static ListNode reverseKGroup(ListNode head, int k) {
        if (k == 1 || head == null || head.next == null) {
            return head;
        }
        int m = 0;
        ListNode node = head;
        ListNode param = node;
        while (node != null) {
            if (m == k) {
                ListNode rev = reverse(param);
                rev.next = reverseKGroup(node.next, k);
            }
            node = node.next;
            m++;
        }
        return null;
    }

    public static ListNode reverse(ListNode node) {
        while (node != null) {
            node.next.next = node;
            node = reverse(node.next);
        }
        return node;
    }
}

 class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}