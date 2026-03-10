package july.daily;

public class Class83 {

    public static void main(String[] args) {
        ListNode n1 = new ListNode(1);
        ListNode n1_2 = new ListNode(1);
        ListNode n2 = new ListNode(2);
        ListNode n3 = new ListNode(3);
        ListNode n32 = new ListNode(3);
        ListNode n4 = new ListNode(4);
        ListNode n42 = new ListNode(4);
        ListNode n5 = new ListNode(5);
        n1.next = n1_2;
        n1_2.next = n2;
        n2.next = n3;
        n3.next = n32;
        n32.next = n4;
        n4.next = n42;
        n42.next = n5;
        ListNode res = deleteDuplicates(n1);
        while (res!=null) {
            System.out.println(res.val);
            res = res.next;
        }
    }

    public static ListNode deleteDuplicates(ListNode head) {
        while (head!=null && head.next != null) {
            if (head.next != null && head.val != head.next.val) {
                break;
            }
            head = head.next;
        }
        ListNode pre = head;
        ListNode cur = head;
        while (cur != null) {
            if (cur.next != null && cur.val == cur.next.val) {
                pre.next = cur.next;
            } else {
                pre = cur;
            }
            cur = cur.next;
        }
        return head;
    }

}

 class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}