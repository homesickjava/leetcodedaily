package jisuanzhihun;

import common.TreeNode;

import java.util.Stack;

public class Class938 {

    public static void main(String[] args) {

    }

    public static int rangeSumBST(TreeNode root, int low, int high) {
        int sum = 0;
        Stack<TreeNode> stack = new Stack<>();
        stack.add(root);
        while (!stack.isEmpty()) {
            TreeNode cur = stack.pop();
            if (cur.val >= low && cur.val <= high) {
                sum += cur.val;
            }
            if (cur.left != null) stack.add(cur.left);
            if (cur.right != null) stack.add(cur.right);
        }
        return sum;
    }

}
