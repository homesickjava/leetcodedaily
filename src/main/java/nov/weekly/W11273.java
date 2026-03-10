package nov.weekly;

import common.ListNode;

import java.util.*;

public class W11273 {

    public static void main(String[] args) {
        ListNode node = new ListNode(998, new ListNode(961, new ListNode(943,
                new ListNode(721, new ListNode(522, new ListNode(133,
                        new ListNode(616, new ListNode(300, new ListNode(862,
                                new ListNode(715, new ListNode(272, new ListNode(543,
                                        new ListNode(275, new ListNode(656, new ListNode(623,
                                                new ListNode(317, new ListNode(908, new ListNode(880,
                                                        new ListNode(920, new ListNode(559, new ListNode(698)))))))))))))))))))));
        ListNode ans = removeNodes(node);
        while (ans != null) {
            System.out.println(ans.val);
            ans = ans.next;
        }
    }

    public static ListNode removeNodes(ListNode head) {
        ListNode node = head;
        int max = node.val; //存储之前节点的最大值
        ListNode newnode = node;
        Deque<ListNode> queue = new LinkedList<>();
        while (node != null && node.next != null) {
            if (node.val < node.next.val) {
                if (max < node.next.val) {
                    //前面的节点都作废
                    max = node.next.val;
                    queue.clear();
                } else {
                    //删除所有小于node.next.val的点
                    while (!queue.isEmpty() && queue.getLast().val < node.next.val) {
                        queue.removeLast();
                    }
                }
            } else {
                queue.addLast(node);
            }
            node = node.next;
        }
        if (node != null)
            queue.addLast(node);
        newnode = queue.isEmpty() ? newnode : queue.poll();
        ListNode curHead = newnode;
        while (!queue.isEmpty()) {
            curHead.next = queue.removeFirst();
            curHead = curHead.next;
        }
        return newnode;
    }

    public static ListNode removeNodes2(ListNode head) {
        ListNode node = head;
        ListNode pre = null;
        ListNode ans = null;
        int headNum = 0;
        while (node != null && node.next != null) {
            if (node.val < node.next.val) {
                headNum = Math.max(headNum, node.next.val);
                if (pre == null) {
                    pre = node.next;
                    node = node.next;
                } else {
                    pre.next = node.next;
                    node = node.next;
                }
                if (ans == null) {
                    ans = pre;
                    headNum = ans.val;
                }
            } else {
                pre = node;
                node = node.next;
            }
        }

        if (ans == null)
            return head;

        ListNode res = ans;
        while (res != null && res.val < headNum) {
            res = res.next;
        }

        return res;
    }


}
