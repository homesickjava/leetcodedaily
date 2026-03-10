package oct.citi;

import common.TreeNode;

import java.util.LinkedList;
import java.util.Queue;

/**
 * 二叉树的前序、中序、后序遍历
 * 二叉树的按层序列化
 * 二叉树的按层反序列化
 */
public class BiaTree {

    public static void main(String[] args) {
        TreeNode node = new TreeNode(5, new TreeNode(3,
                                                    new TreeNode(1), new TreeNode(4)),
                                            new TreeNode(2,
                                                    new TreeNode(8), new TreeNode(9)));
//        f(node);
        Queue<String> ans = levelSerial(node);
        while (!ans.isEmpty())
            System.out.println(ans.poll());
    }

    //先序、中序、后序遍历
    public static void f(TreeNode head) {
        if (head == null) {
            return;
        }
        f(head.left);
        f(head.right);
        System.out.println(head.val);
    }

    //按层序列化
    public static Queue<String> levelSerial(TreeNode head) {
        if (head == null) {
            return null;
        }
        Queue<String> ans = new LinkedList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        ans.add(String.valueOf(head.val));
        queue.add(head);
        while (!queue.isEmpty()) {
            TreeNode cur = queue.poll();
            if (cur.left != null) {
                ans.add(String.valueOf(cur.left.val));
                queue.add(cur.left);
            } else {
                ans.add(null);
            }
            if (cur.right != null) {
                ans.add(String.valueOf(cur.right.val));
                queue.add(cur.right);
            } else {
                ans.add(null);
            }
        }
        return ans;
    }

    public static TreeNode buildByLevelSerial(Queue<String> levellist) {
        if (levellist == null || levellist.size() == 0) {
            return null;
        }
        TreeNode node = createNode(levellist.poll());
        Queue<TreeNode> queue = new LinkedList<>();
        if (node != null) {
            queue.add(node);
        }
        while (!queue.isEmpty()) {
            TreeNode cur = queue.poll();
            cur.left = createNode(levellist.poll());
            cur.right = createNode(levellist.poll());
            if (cur.left != null) {
                queue.add(cur.left);
            }
            if (cur.right != null) {
                queue.add(cur.right);
            }
        }
        return node;
    }

    public static TreeNode createNode(String val) {
        if (val == null) {
            return null;
        }
        return new TreeNode(Integer.valueOf(val));
    }
}
