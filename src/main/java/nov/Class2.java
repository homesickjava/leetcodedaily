package nov;

import common.ListNode;


public class Class2 {

    public static void main(String[] args) {
        ListNode node1 = new ListNode(9, new ListNode(9, new ListNode(9, new ListNode(9, new ListNode(9, new ListNode(9, new ListNode(9)))))));
        ListNode node2 = new ListNode(9, new ListNode(9, new ListNode(9, new ListNode(9))));
        Class2 obj = new Class2();
        ListNode ans = obj.addTwoNumbers(node1, node2);
        while (ans != null) {
            System.out.println(ans.val);
            ans = ans.next;
        }
    }

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode pre = new ListNode(0);
        ListNode cur = pre;
        int carry = 0;
        while (l1 != null || l2 != null) {
            int x = l1 == null ? 0 : l1.val;
            int y = l2 == null ? 0 : l2.val;
            int sum = x + y + carry;
            carry = sum / 10;
            sum = sum % 10;
            cur.next = new ListNode(sum);
            cur = cur.next;
            if (l1 != null) l1 = l1.next;
            if (l2 != null) l2 = l2.next;
        }
        if (carry == 1)
            cur.next = new ListNode(1);
        return pre.next;
    }

    public ListNode addTwoNumbers3(ListNode l1, ListNode l2) {
        if (l1 == null && l2 == null) {
            return l1;
        } else if (l1 == null) {
            return l2;
        } else if (l2 == null) {
            return l1;
        }
        ListNode node1 = l1;
        ListNode node2 = l2;
        ListNode head1 = reverse(node1, 0);
        int len1 = len;
        ListNode head2 = reverse(node2, 0);
        int len2 = len;
        ListNode ans1 = head1;
        ListNode ans2 = head2;
        ListNode ans = len1 >= len2 ? l1 : l2;
        boolean jinwei = false;
        while (head1 != null && head2 != null) {
            int addSum = head1.val + head2.val;
            if (jinwei) {
                addSum += 1;
                jinwei = false;
            }
            if (addSum > 9) {
                jinwei = true;
                addSum -= 10;
            }
            if (ans == l1) {
                head1.val = addSum;
            } else {
                head2.val = addSum;
            }
            head1 = head1.next;
            head2 = head2.next;
        }
        ListNode h1 = null;
        while (head1 != null) {
            if (jinwei) {
                head1.val = head1.val + 1;
                jinwei = false;
                if (head1.val > 9) {
                    jinwei = true;
                    head1.val = head1.val - 10;
                }
            }
            h1 = head1;
            head1 = head1.next;
        }
        ListNode paren = null;
        if (jinwei) {
            paren = new ListNode(1);
            h1.next = paren;
            ans = reverse(ans1, 1);
        }
        jinwei = false;
        ListNode h2 = null;
        while (head2 != null) {
            if (jinwei) {
                head2.val = head2.val + 1;
                jinwei = false;
                if (head2.val > 9) {
                    jinwei = true;
                    head2.val = head2.val - 10;
                }
            }
            h2 = head2;
            head2 = head2.next;
        }
        ListNode r2 = reverse(h2, 2);
        if (jinwei) {
            paren = new ListNode(1);
            r2.next = paren;
            ans = reverse(ans2, 2);
        }
        return ans;
    }

    int len = 0;
    public ListNode reverse(ListNode node, int k) {
        if (node == null) {
            len = k;
            return null;
        }
        node.next = reverse(node.next, k + 1);
        return node;
    }

    public static ListNode addTwoNumbers2(ListNode l1, ListNode l2) {
        if (l1 == null && l2 == null) {
            return l1;
        } else if (l1 == null) {
            return l2;
        } else if (l2 == null) {
            return l1;
        }
        ListNode head1 = l1;
        ListNode head2 = l2;
        int len1 = 0;
        int len2 = 0;
        while (head1 != null) {
            head1 = head1.next;
            len1++;
        }
        while (head2 != null) {
            head2 = head2.next;
            len2++;
        }
        int max = 0, min = 0;
        ListNode ans = null;
        ListNode other = null;
        if (len1 >= len2) {
            max = len1;
            min = len2;
            ans = l1;
            other = l2;
        } else {
            max = len2;
            min = len1;
            ans = l2;
            other = l1;
        }
        int cha = max - min;
        ListNode parent = null;
        ListNode head = ans;
        while (cha > 0) {
            parent = ans;
            ans = ans.next;
            cha--;
        }
        while (ans != null){
            int addSum = (int)ans.val + (int)other.val;
            if (addSum >= 10) {
                if (parent == null) {
                    parent = new ListNode(0);
                    head = parent;
                }
                parent.val = (int)parent.val + 1;
                ans.val = addSum - 10;
                parent.next = ans;
            } else {
                ans.val = addSum;
            }
            parent = ans;
            ans = ans.next;
            other = other.next;
        }
        return head;
    }



}
