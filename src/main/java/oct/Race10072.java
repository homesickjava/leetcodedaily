package oct;

import java.util.Stack;

public class Race10072 {

    public static void main(String[] args) {
        TreeNode n = new TreeNode(3, new TreeNode(1, new TreeNode(3), new TreeNode(8)), new TreeNode(7, null, new TreeNode(4)));
        TreeNode ans = expandBinaryTree(n);
        System.out.println(ans.val);
    }

    public static TreeNode expandBinaryTree(TreeNode root) {
        if (root == null) {
            return null;
        }
        if (root.left == null && root.right == null) {
            return root;
        }
        Stack<TreeNode> stack = new Stack<>();
        stack.add(root);
        while (!stack.isEmpty()) {
            TreeNode cur = stack.pop();
            if (cur.left != null) {
                TreeNode nnode = new TreeNode(-1);
                TreeNode lnode = cur.left;
                cur.left = nnode;
                nnode.left = lnode;
                stack.add(lnode);
            }
            if (cur.right != null) {
                TreeNode nnode = new TreeNode(-1);
                TreeNode rnode = cur.right;
                cur.right = nnode;
                nnode.right = rnode;
                stack.add(rnode);
            }
        }
        return root;
    }

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }
}
