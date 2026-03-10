package oct;

import common.TreeNode;

import java.util.LinkedList;
import java.util.Queue;

public class Class100 {

    public static void main(String[] args) {
        TreeNode p = new TreeNode(1, new TreeNode(2), null);
        TreeNode q = new TreeNode(1, null, new TreeNode(2));
        System.out.println(isSameTree(p, q));
    }

    public static boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) {
            return true;
        } else if ((p == null && q != null) || (p != null  && q == null)) {
            return false;
        }
        boolean f = true;
        Queue<TreeNode> queue = new LinkedList<>();
        Queue<TreeNode> queue2 = new LinkedList<>();
        queue.add(p);
        queue2.add(q);
        while (!queue.isEmpty() && !queue2.isEmpty()) {
            TreeNode cur = queue.poll();
            TreeNode cur2 = queue2.poll();
            if ((cur != null && cur2 != null && cur.val != cur2.val) ||
                    (cur == null && cur2 != null) ||
                    (cur != null && cur2 == null)) {
                f = false;
                break;
            }
            if (cur != null) {
                queue.add(cur.left);
                queue.add(cur.right);
            }
            if (cur2 != null) {
                queue2.add(cur2.left);
                queue2.add(cur2.right);
            }
        }
        return f;
    }

}
