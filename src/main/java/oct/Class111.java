package oct;

import common.TreeNode;

public class Class111 {

    public static void main(String[] args) {
        TreeNode node = new TreeNode(3, new TreeNode(9), new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        Class111 obj = new Class111();
        System.out.println(obj.minDepth(node));
    }

    public int minDepth(TreeNode root) {
        int height = 0;
        if (root == null) {
            return height;
        }
        return dfs(root, 1);
    }

    int ans = Integer.MAX_VALUE;
    public int dfs(TreeNode root, int height) {
        if (root.left == null && root.right == null) {
            return height;
        }
        if (root.left != null) {
            ans = Math.min(ans, dfs(root.left, 1 + height));
        }
        if (root.right != null) {
            ans = Math.min(ans, dfs(root.right, 1 + height));
        }
        return ans;
    }
}
