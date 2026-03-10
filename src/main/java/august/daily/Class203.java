package august.daily;



public class Class203 {

    public static void main(String[] args) {
        Class203 obj = new Class203();
//        ListNode node = new ListNode(1, new ListNode(2, new ListNode(6, new ListNode(3, new ListNode(4, new ListNode(5, new ListNode(6)))))));
        ListNode node = new ListNode(1, new ListNode(2));
        ListNode ans = obj.removeElements(node, 1);
        while (ans != null) {
            System.out.println(ans.val);
            ans = ans.next;
        }
    }

    ListNode node = null;

    public ListNode removeElements(ListNode head, int val) {
        if (head == null || (head.next == null && head.val == val)) {
            return null;
        }
        node = head;
        if (head.val == val) {
            while (head != null && head.val == val) {
                head = head.next;
            }
        }
        if (node != null)
            process(node, val);
        else
            return null;
        return head;
    }

    public void process(ListNode head, int val) {
        if (head == null) {
            return ;
        } else {
            if (head.val == val) {
                while (head != null && head.val == val) {
                    head = head.next;
                }
                process(head, val);
            } else {
                if (head.next != null && head.next.val == val) {
                    ListNode parent = head;
                    head = head.next;
                    while (head != null && head.val == val) {
                        head = head.next;
                    }
                    parent.next = head;
                    process(parent, val);
                } else {
                    head = head.next;
                    process(head, val);
                }
            }
        }
    }

}
