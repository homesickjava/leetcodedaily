package lc202404;

import common.TreeNode;

import java.util.Stack;

public class Class1379 {

    public static void main(String[] args) {

    }

    public static final TreeNode getTargetCopy(final TreeNode original,
                                               final TreeNode cloned,
                                               final TreeNode target) {
        TreeNode ans = cloned;
        Stack<TreeNode> stack = new Stack<>();
        stack.add(cloned);
        while (!stack.isEmpty()) {
            TreeNode cur = stack.pop();
            if (cur.val == target.val) return cur;
            if (cur.left != null) stack.add(cur.left);
            if (cur.right != null) stack.add(cur.right);
        }
        return null;
    }

}
