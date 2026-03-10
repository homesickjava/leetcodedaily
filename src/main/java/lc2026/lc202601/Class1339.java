package lc2026.lc202601;

import common.TreeNode;

import java.util.LinkedList;

public class Class1339 {

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1, null, new TreeNode(2, new TreeNode(3), new TreeNode(4, new TreeNode(5), new TreeNode(6))));
        System.out.println(maxProduct(root));
    }


    public static int maxProduct(TreeNode root) {
        LinkedList<TreeNode> queue = new LinkedList<TreeNode>();
        TreeNode node = root;
        queue.add(node);
        int sum = 0;
        while (!queue.isEmpty()) {
            TreeNode cur =  queue.poll();
            sum += cur.val;
            if (cur.left != null)
                queue.add(cur.left);
            if (cur.right != null)
                queue.add(cur.right);
        }
        node = root;
        queue.add(node);
        while (node != null) {
            int v = node.val;
            int left = getSum(node.left);
            int right = getSum(node.right);
            max = Math.max(max, Math.max((v + left) * right, (v + right) * left));
        }
        return max;
    }

    static int nodeSum = 0, max = 0;

    public static int getSum(TreeNode node) {
        if (node == null) return 0;
        return nodeSum + getSum(node.left) + getSum(node.right);
    }
}
