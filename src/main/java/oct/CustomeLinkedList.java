package oct;

import common.ListNode;

public class CustomeLinkedList{

    private ListNode head;
    private ListNode tail;
    private int size;

    public CustomeLinkedList() {

    }

    public ListNode add(ListNode node ) {
        if (head == null) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        size++;
        return head;
    }

    public ListNode remove(ListNode node) {
        ListNode cur = head;
        ListNode last = cur;
        while (cur != null) {
            if (cur.equals(node)) {
                last.next = cur.next;
            }
            last = cur;
            cur = cur.next;
        }
        size--;
        return head;
    }

    public int getSize() {
        return size;
    }


}
