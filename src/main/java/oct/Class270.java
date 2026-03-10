package oct;

import common.TreeNode;

import java.util.Stack;

public class Class270 {

    public static void main(String[] args) {
        TreeNode node = new TreeNode(4, new TreeNode(2, new TreeNode(1), new TreeNode(3)), new TreeNode(5));
        System.out.println(closestValue(node, 3.714286));
    }

    public static int closestValue(TreeNode root, double target) {
        if (root == null) {
            return 0;
        }
        Stack<TreeNode> stack = new Stack<>();
        stack.add(root);
        double min = Integer.MAX_VALUE;
        int ans = 0;
        while (!stack.isEmpty()) {
            TreeNode cur = stack.pop();
            if (Math.abs(cur.val - target) < min) {
                ans = cur.val;
                min = Math.abs(cur.val - target);
            }
            if (cur.left != null)
                stack.add(cur.left);
            if (cur.right != null)
                stack.add(cur.right);
        }
        return ans;
    }

}
