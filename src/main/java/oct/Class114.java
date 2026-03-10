package oct;

import common.TreeNode;

import java.util.Stack;

public class Class114 {

    public static void main(String[] args) {
        TreeNode node = new TreeNode(1, new TreeNode(2, new TreeNode(3), new TreeNode(4)), new TreeNode(5, null, new TreeNode(6)));
        Class114 obj = new Class114();
        obj.flatten(node);
        System.out.println(node.val);
    }

    TreeNode parent = null;
    Stack<TreeNode> stack = new Stack<>();
    public void flatten(TreeNode root) {
        if (root == null) {
            return;
        }
        stack.add(root);
        while (!stack.isEmpty()) {
            TreeNode cur = stack.pop();
            if (parent != null) {
                parent.left = null;
                parent.right = cur;
            }
            if (cur.right != null) {
                stack.push(cur.right);
            }
            if (cur.left != null) {
                stack.push(cur.left);
            }
            parent = cur;
        }
    }

}
