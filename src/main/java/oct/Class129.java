package oct;

import common.TreeNode;


public class Class129 {

    public static void main(String[] args) {
        Class129 obj = new Class129();
        TreeNode node = new TreeNode(0, new TreeNode(1), null);
        System.out.println(obj.sumNumbers(node));
    }

    public int sumNumbers(TreeNode root) {
        if (root == null) {
            return 0;
        }
        if (root.left == null && root.right == null) {
            return root.val;
        }
        process(root, new StringBuilder());
        return sum;
    }

    int sum = 0;
    public void process(TreeNode node, StringBuilder sb) {
        if (node == null) {
            return;
        }
        if (node.left == null && node.right == null) {
            sb.append(node.val);
            sum += Integer.parseInt(sb.toString());
            return;
        }
        sb.append(node.val);
        process(node.left, new StringBuilder(sb));
        process(node.right, new StringBuilder(sb));
    }

}
