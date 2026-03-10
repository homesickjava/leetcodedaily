package oct;


import common.ListNode;

import java.util.ArrayList;
import java.util.List;


public class Class817 {

    public static void main(String[] args) {
        ListNode head = new ListNode(0, new ListNode(1, new ListNode(2, new ListNode(3))));
        int []nums = new int[]{0,1,3};
        System.out.println(numComponents(head, nums));
    }

    public static int numComponents(ListNode head, int[] nums) {
        if (nums == null || head == null || nums.length == 0) {
            return 0;
        }
        int ans = 0;
        ListNode cur = head;
        List<Integer> list = new ArrayList<>();
        for (int k : nums)
            list.add(k);
        while (cur != null) {
            if (list.contains(cur.val)) {
                while (cur != null && list.contains(cur.val)) {
                    cur = cur.next;
                }
                ans++;
            }
            if (cur != null) {
                cur = cur.next;
            }
        }
        return ans;
    }

    public static int numComponents2(ListNode head, int[] nums) {
        if (nums == null || head == null || nums.length == 0) {
            return 0;
        }
        StringBuilder sb = new StringBuilder();
        ListNode node = head;
        while (node != null) {
            sb.append(node.val);
            node = node.next;
        }
        String s = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        for (int i = 0; i < nums.length; i++) {
            sb2.append(nums[i]);
        }
        String s2 = sb2.toString();
        int ans = 0;
        for (int i = 0; i < s.length(); i++) {
            int l = i;
            int r = l + 1;
            boolean f = false;
            while (l <= r && r <= s2.length()) {
                String sub = s2.substring(l, r);
                if (s.indexOf(sub) >= 0) {
                    f = true;
                    r++;
                } else {
                    i=r-2;
                    break;
                }
            }
            if (f) {
                ans++;
            }
            if (i == s2.length() - 1) {
                break;
            }
        }
        return ans;
    }


}
