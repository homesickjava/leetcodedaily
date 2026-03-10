package august.daily;

import java.util.PriorityQueue;

public class Class23 {

    public static void main(String[] args) {
        ListNode []lists = new ListNode[3];
        lists[0] = new ListNode(-2, new ListNode(-1, new ListNode(-1, new ListNode(-1))));
        lists[1] = null;
        ListNode ans = mergeKLists(lists);
        System.out.println(ans.val);
    }

    public static ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> pqueue = new PriorityQueue<>((a, b) -> a.val - b.val);
        for (int i = 0; i < lists.length; i++) {
            ListNode node = lists[i];
            while (node != null) {
                pqueue.add(node);
                node = node.next;
            }
        }
        ListNode head = pqueue.isEmpty() ? null : pqueue.poll();
        ListNode node = head;
        while (!pqueue.isEmpty()) {
            node.next = pqueue.poll();
            node = node.next;
        }
        return head;
    }


}
