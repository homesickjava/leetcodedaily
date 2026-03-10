package nov;

import common.TreeNode;

import java.util.Stack;

public class Class998 {

    public TreeNode insertIntoMaxTree(TreeNode root, int val) {
        if (val > root.val) {
            TreeNode node = new TreeNode(val, root, null);
            return node;
        }
        Stack<TreeNode> stack = new Stack<>();
        stack.add(root);
        while (root != null && !stack.isEmpty()) {

        }
        return null;
    }


}
