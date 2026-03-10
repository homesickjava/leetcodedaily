package oct;

import common.TreeNode;

import java.util.Stack;

public class Class124 {

    public static void main(String[] args) {
        Class124 obj = new Class124();
        TreeNode node = new TreeNode(-10, new TreeNode(9), new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        System.out.println(obj.maxPathSum(node));
    }

    public int maxPathSum(TreeNode root) {
        if (root == null) {
            return 0;
        }
        if (root.left == null && root.right == null) {
            return root.val;
        }
        Stack<TreeNode> stack = new Stack<>();
        stack.add(root);
        while (!stack.isEmpty()) {
            TreeNode cur = stack.pop();

        }
        return 0;
    }

    public int process(TreeNode node, TreeNode left, TreeNode right, int sum) {
        if (node == null) {
            return 0;
        } else {
            if (node.val > 0) {
                sum += node.val;
                return sum;
            }
            if (left != null && right != null) {
                //1, 要node，及左右孩子节点都要
                int max = node.val + left.val + right.val;
                max = Math.max(max, node.val + left.val);
                max = Math.max(max, node.val + right.val);
                max = Math.max(max, node.val);
                if (max == node.val) {
                    sum += node.val;
                    return sum;
                } else if (max == node.val + left.val) {
                    sum += node.val + left.val;
                    return process(left, left.left, left.right, sum);
                } else if (max == node.val + right.val) {
                    sum += node.val + right.val;
                    return process(right, right.left, right.right, sum);
                } else {
                    sum += node.val + left.val + right.val;
                    return Math.max(process(left, left.left, left.right, sum), process(right,right.left, right.right, sum));
                }
            }
        }
        return sum;
    }





}
