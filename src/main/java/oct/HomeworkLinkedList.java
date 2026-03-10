package oct;

public class HomeworkLinkedList {

    public static void main(String[] args) {
//        TreeNode head = new TreeNode(3, new TreeNode(2, new TreeNode(5, new TreeNode(8, new TreeNode(7)))));
        TreeNode head = new TreeNode(3, new TreeNode(2, new TreeNode(5, new TreeNode(8, new TreeNode(7, new TreeNode(12))))));
//        TreeNode mid = getMidNode2(head);
        System.out.println(getNodeCount(head));
    }

    public static int getNodeCount(TreeNode head) {
        int ans = 0;
        while (head != null) {
            head = head.next;
            ans++;
        }
        return ans;
    }

    //输入链表头结点，奇数返回中点
    //输入链表头结点，偶数返回下中点
    public static TreeNode getMidNode(TreeNode head) {
        TreeNode fast = head;
        TreeNode slow = head;
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }
        return slow;
    }

    //输入链表头结点，奇数返回中点前一个
    //输入链表头结点，偶数返回上中点
    //输入链表头结点，偶数返回下中点前一个
    public static TreeNode getMidNode2(TreeNode head) {
        TreeNode fast = head;
        TreeNode slow = head;
        int i = 0;
        while (fast != null && fast.next != null) {
            if (i % 2 == 0) {
                fast = fast.next.next;
            } else {
                slow = slow.next;
            }
            i++;
        }
        return slow;
    }

    //输入链表头结点，偶数返回上中点前一个
    public static TreeNode getMidNode3(TreeNode head) {
        TreeNode fast = head;
        TreeNode slow = head;
        int i = 0;
        while (fast != null && fast.next != null) {
            if (i < 2) {
                fast = fast.next.next;
            } else {
                if (i % 2 == 0) {
                    slow = slow.next;
                } else {
                    fast = fast.next.next;
                }
            }
            i++;
        }
        return slow;
    }

    static class TreeNode {
        int val;
        TreeNode next;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode next) {
            this.val = val;
            this.next = next;
        }
    }
}

