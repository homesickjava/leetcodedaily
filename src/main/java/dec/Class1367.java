package dec;

import common.ListNode;
import common.TreeNode;

import java.util.LinkedList;
import java.util.Queue;

public class Class1367 {

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1, new TreeNode(4, null, new TreeNode(2, new TreeNode(1), null)), new TreeNode(4, new TreeNode(2, new TreeNode(6), new TreeNode(8, new TreeNode(1), new TreeNode(3))), null));
        ListNode head = new ListNode(1, new ListNode(4, new ListNode(2, new ListNode(6))));
//        TreeNode root = new TreeNode(2, null, new TreeNode(2, null, new TreeNode(2, null, new TreeNode(1))));
//        ListNode head = new ListNode(2, new ListNode(2, new ListNode(1)));
        System.out.println(isSubPath(head, root));
    }

    public static boolean isSubPath(ListNode head, TreeNode root) {
        Queue<TreeNode> rootList = new LinkedList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            TreeNode cur = queue.poll();
            if (cur.val == head.val) {
                rootList.add(cur);
            }
            if (cur.left != null) queue.add(cur.left);
            if (cur.right != null) queue.add(cur.right);
        }
        boolean f = false;
        while (!rootList.isEmpty()) {
            f = f | dfs(rootList.poll(), head, false);
        }
        return f;
    }

    public static boolean isSubPath2(ListNode head, TreeNode root) {
        return dfs(root, head, false);
    }

    public static boolean dfs(TreeNode root, ListNode head, boolean result) {
        if (root == null || head == null) {
            return result ;
        }
        boolean sameValue = root.val == head.val;
        if (head == null) {
            if (root.left == null && root.right == null)
                return result;
        }
        boolean f1 = false, f2 = false;
        if (root.left == null && root.right == null) {
            if (head.next == null)
                return result && root.val == head.val;
            else
                return false;
        }
        if (root.left != null)
            f1 = dfs(root.left, sameValue ? head.next : head, sameValue);
        if (root.right != null)
            f2 = dfs(root.right, sameValue ? head.next : head, sameValue);
        return f1 || f2;
    }

}
