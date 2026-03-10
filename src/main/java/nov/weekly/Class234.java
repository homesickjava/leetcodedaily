package nov.weekly;

import common.ListNode;

public class Class234 {

    public static void main(String[] args) {
        ListNode node = new ListNode(1, new ListNode(2));
        System.out.println(isPalindrome(node));
    }

    public static boolean isPalindrome(ListNode head) {
        if (head == null)
            return true;
        int n = 0;
        ListNode node = head;
        while (node != null) {
            n++;
            node = node.next;
        }
        int []arr = new int[n];
        int idx = 0;
        while (head != null) {
            arr[idx++] = (int)head.val;
            head = head.next;
        }
        for (int i = 0; i < n/2; i++) {
            if (arr[i] != arr[n - 1 - i]) {
                return false;
            }
        }
        return true;
    }

}
