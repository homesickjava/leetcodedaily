package oct;

import common.TreeNode;

import java.util.*;


public class Class99 {

    public static void main(String[] args) {
        TreeNode t = new TreeNode(2, new TreeNode(3), new TreeNode(1));
        recoverTree(t);
        System.out.println(t.val);
    }

    public static void recoverTree(TreeNode root) {
        if (root == null || (root.left == null && root.right == null)) {
            return;
        }
        Stack<TreeNode> stack = new Stack<>();
        stack.add(root);
        while (!stack.isEmpty()) {
            TreeNode cur = stack.pop();
            if (cur != null) {
                int c = cur.val;
                if (cur.left != null && cur.right != null && cur.left.val > cur.right.val) {
                    int l = cur.left.val;
                    int r = cur.right.val;
                    cur.left.val = r;
                    cur.right.val = l;
                }
                if (cur.left != null) {
                    if (cur.left.val > cur.val) {
                        int l = cur.left.val;
                        cur.val = l;
                        cur.left.val = c;
                    } else if (cur.left.right != null && c < cur.left.right.val) {
                        int lr = cur.left.right.val;
                        cur.val = lr;
                        cur.left.right.val = c;
                    }
                }
                if (cur.right != null) {
                    if (cur.val > cur.right.val) {
                        int r = cur.right.val;
                        cur.val = r;
                        cur.right.val = c;
                    } else if (cur.right.left != null && c > cur.right.left.val) {
                        int rl = cur.right.left.val;
                        cur.val = rl;
                        cur.right.left.val = c;
                    }
                }
                if (cur.left != null) {
                    stack.add(cur.left);
                }
                if (cur.right != null) {
                    stack.add(cur.right);
                }
            }
        }
    }

    public static void recoverTree2(TreeNode root) {
        if (root == null || (root.left == null && root.right == null)) {
            return;
        }
        List<TreeNode> list = new ArrayList<>();
        in(root,list);
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i).val <= list.get(i - 1).val ) {
                TreeNode tmp = list.get(i);
                list.remove(i);
                list.add(i, list.get(i-1));
                list.remove(i-1);
                list.add(i-1, tmp);
                break;
            }
        }
    }

    public static void in(TreeNode head, List<TreeNode> list) {
        if (head == null) {
            return;
        }
        in(head.left, list);
        list.add(head);
        in(head.right, list);
    }

}
