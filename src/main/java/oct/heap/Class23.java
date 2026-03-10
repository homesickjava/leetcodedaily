package oct.heap;

import java.util.*;

public class Class23 {

    public static void main(String[] args) {
        ListNode list[] = new ListNode[3];
        ListNode l0 = new ListNode(-2, new ListNode(-1, new ListNode(-1, new ListNode(-1))));
//        ListNode l0 = new ListNode(1, new ListNode(4, new ListNode(5)));
//        ListNode l1 = new ListNode(1, new ListNode(3, new ListNode(4)));
//        ListNode l2 = new ListNode(2, new ListNode(6));
        list[0] = l0;
//        list[1] = l1;
//        list[2] = l2;
        ListNode head = mergeKLists(list);
        System.out.println(head.val);
    }

    public static ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0) {
            return null;
        }
        if (lists.length == 1) {
            return lists[0];
        }
        ListNode bak = null;
        int count = 0;
        for (int i = 0; i < lists.length; i++) {
            bak = lists[i];
            while (bak != null) {
                count++;
                bak = bak.next;
            }
        }
        if (count == 0) {
            return null;
        }
        ListNode arr[] = new ListNode[count];
        int idx = 0;
        for (int i = 0; i < lists.length; i++) {
            bak = lists[i];
            while (bak != null) {
                arr[idx++] = bak;
                bak = bak.next;
            }
        }
        Arrays.sort(arr, new MyNodeComparator());
        ListNode ans = arr[0];
        for (int i = 0; i < arr.length - 1; i++) {
            arr[i].next = arr[i+1];
        }
        return ans;
    }



    static class MyNodeComparator implements Comparator<ListNode> {
        @Override
        public int compare(ListNode o1, ListNode o2) {
            return o1.val - o2.val;
        }
    }
}


class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}
