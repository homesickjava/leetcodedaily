package lc2025.lc202511;

import common.ListNode;

import java.util.HashSet;
import java.util.Set;

public class Class3217 {

    public static void main(String[] args) {
        int nums[] = new int[]{6,4};
        ListNode head = new ListNode(5, new ListNode(6, new ListNode(1, new ListNode(4))));
        ListNode res = modifiedList(nums, head);
        while (res != null) {
            System.out.println(res.val);
            res = res.next;
        }
    }

    public static ListNode modifiedList(int[] nums, ListNode head) {
        Set<Integer> set = new HashSet<>();
        for (int k : nums) { set.add(k); }
        ListNode cur = head;
        ListNode res = null;
        ListNode ans = null;
        while (cur != null) {
            if (!set.contains(cur.val)) {
                if (res == null) {
                    res = new ListNode(cur.val);
                    ans = res;
                } else {
                    res.next = new ListNode(cur.val);
                    res = res.next;
                }
            }
            cur = cur.next;
        }
        return ans;
    }

}
