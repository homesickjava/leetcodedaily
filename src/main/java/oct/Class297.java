package oct;

import common.TreeNode;

import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Stack;

public class Class297 {

    public static void main(String[] args) {
        TreeNode node = new TreeNode(1, new TreeNode(2), new TreeNode(3, new TreeNode(4), new TreeNode(5)));
        System.out.println(serialize(node));
    }

    public static String serialize(TreeNode root) {
        if (root == null) {
            return null;
        }
        Stack<TreeNode> stack = new Stack<>();
        StringBuilder sb = new StringBuilder();
        stack.add(root);
        while (!stack.isEmpty()) {
            TreeNode cur = stack.pop();
            if (cur == null) {
                sb.append("null").append(",");
            } else {
                sb.append(cur.val).append(",");
                stack.add(cur.right);
                stack.add(cur.left);
            }
        }
        return sb.toString();
    }

    public TreeNode deserialize(String data) {
        if (data == null) {
            return null;
        }
        return null;
    }


}
