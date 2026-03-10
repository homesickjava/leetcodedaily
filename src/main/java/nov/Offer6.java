package nov;

import common.ListNode;
import java.util.ArrayList;
import java.util.List;

public class Offer6 {

    public static void main(String[] args) {
        Offer6 of = new Offer6();
        ListNode node = new ListNode(1);
        int []ans = of.reversePrint(node);
        for (int k : ans)
            System.out.println(k);
    }

    List<Integer> list = new ArrayList<>();
    public int[] reversePrint(ListNode head) {
        rever(head);
        int []ans = new int[list.size()];
        if (head == null)
            return ans;
        ListNode node = head;
        for (int j = 0; j < list.size(); j++) {
            ans[j] = list.get(j);
        }
        return ans;
    }

    public ListNode rever(ListNode head) {
        if (head == null) return null;
        head.next = rever(head.next);
        list.add((int)head.val);
        return head;
    }

    public static int[] reversePrint2(ListNode head) {
        int []arr = new int[0];
        if (head == null) {
            return arr;
        }
        int n = 0;
        ListNode node = head;
        while (node != null) {
            node = node.next;
            n++;
        }
        arr = new int[n];
        int idx = 0;
        while (head != null) {
            arr[idx++] = (int)head.val;
            head = head.next;
        }
        for (int i = 0; i < n / 2; i++) {
            int tmp = arr[i];
            arr[i] = arr[n - 1 - i];
            arr[n - 1 - i] = tmp;
        }
        return arr;
    }

}
