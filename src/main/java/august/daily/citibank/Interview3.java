package august.daily.citibank;


import javax.swing.tree.TreeNode;
import java.util.Stack;

public class Interview3 {

    public static void main(String[] args) {
//        TreeNode n5 = new TreeNode(5);
//        TreeNode n4 = new TreeNode(4);
//        TreeNode n8 = new TreeNode(8);
//        TreeNode n11 = new TreeNode(11);
//        TreeNode n13 = new TreeNode(13);
//        TreeNode n4_ = new TreeNode(4);
//        TreeNode n7 = new TreeNode(7);
//        TreeNode n2 = new TreeNode(2);
//        TreeNode n1 = new TreeNode(1);
//        n5.left = n4;
//        n5.right = n8;
//        n4.left = n11;
//        n8.left = n13;
//        n8.right = n4;
//        n11.left = n7;
//        n11.right = n2;
        TreeNode n1 = new TreeNode(1, new TreeNode(2, new TreeNode(3, new TreeNode(4, new TreeNode(5, null, null), null), null), null), null);
//        TreeNode n1 = new TreeNode(1, new TreeNode(2, null, null), null);
        Interview3 obj = new Interview3();
        System.out.println(obj.hasPathSum(n1, 15));
    }

    public boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null)
            return false;
        if (root.left == null && root.right == null) {
            return root.val == targetSum;
        }
        Stack<TreeNode> stack = new Stack<>();
        stack.add(root);
        return process(root, targetSum, root.val);
    }

    public boolean process(TreeNode node, int targetSum, int sum) {
        if (node == null) {
            return sum == targetSum;
        }
        if (node.left == null) {
            return process(node.right, targetSum, sum + (node.right == null ? 0 : node.right.val));
        } else if (node.right == null) {
            return process(node.left, targetSum, sum + (node.left == null ? 0 : node.left.val));
        }
        return process(node.left, targetSum, sum + (node.left == null ? 0 : node.left.val)) ||
                process(node.right, targetSum, sum + (node.right == null ? 0 : node.right.val));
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


