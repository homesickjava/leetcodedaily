package august.daily;

public class Offer078 {

    public static void main(String[] args) {
        ListNode[] lists = new ListNode[2];
        lists[0] = new ListNode(1, new ListNode(4, new ListNode(5)));
        lists[1] = new ListNode(0, new ListNode(2));
//        lists[2] = new ListNode(2, new ListNode(6));
        ListNode node = mergeKLists(lists);
        while (node != null) {
            System.out.println(node.val);
            node = node.next;
        }
    }

    public static ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0) {
            return null;
        }
        if (lists.length == 1) {
            return lists[0];
        }
        int N = lists.length;
        int mergeSize = 1;
        while (mergeSize < N) {
            int L = 0;
            while (L < N) {
                int M = L + mergeSize - 1;
                if (M >= N) {
                    break;
                }
                int R = Math.min(M + mergeSize, N - 1);
                merge(lists, L, M, R);
                L = R + 1;
            }
            if (mergeSize > N /2) {
                break;
            }
            mergeSize <<= 1;
        }
        return lists[0];
    }

    public static void merge(ListNode[] lists, int L, int M, int R) {
        ListNode help[] = new ListNode[lists.length];
        int i = 0;
        int P1 = L;
        int P2 = M + 1;
        while (P1 <= M && P2 <= R) {
            help[i++] = lists[P1].val <= lists[P2].val ?
                    lists[P1++] : lists[P2++];
        }
        while (P1 <= M) {
            help[i++] = lists[P2++];
        }
        while (P2 <= R) {
            help[i++] = lists[P1++];
        }
        for (int j = 0; j < help.length; j++) {
            lists[L + 1] = help[i];
        }
    }

    public static ListNode mergeKLists2(ListNode[] lists) {
        if (lists == null || lists.length == 0) {
            return null;
        }
        if (lists.length == 1) {
            return lists[0];
        }
        int N = lists.length;
        ListNode newnode = null;
        ListNode n1 = null;
        ListNode n2 = null;
        for (int i = 0; i < N; i++) {
            if (lists[i] == null) {
                continue;
            }
            newnode = new ListNode();
            ListNode head = newnode;
            if (n1 == null && n2 == null) {
                n1 = lists[i];
                if (i < N - 1) {
                    n2 = lists[++i];
                } else {
                    return n1;
                }
            } else {
                n2 = lists[i];
            }
            while (n1 != null && n2 != null) {
                if (n1.val <= n2.val) {
                    newnode.val = n1.val;
                    n1 = n1.next;
                } else {
                    newnode.val = n2.val;
                    n2 = n2.next;
                }
                newnode.next = new ListNode();
                newnode = newnode.next;
            }
            while (n1 != null) {
                newnode.val = n1.val;
                n1 = n1.next;
                if (n1 != null && newnode.next == null) {
                    newnode.next = new ListNode();
                }
                newnode = newnode.next;
            }
            while (n2 != null) {
                newnode.val = n2.val;
                n2 = n2.next;
                if (n2 != null && newnode.next == null) {
                    newnode.next = new ListNode();
                }
                newnode = newnode.next;
            }
            n1 = head;
        }
        return n1;
    }

}
