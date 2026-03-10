package nov;

import common.TreeNode;

public class Class236 {

    public static void main(String[] args) {
        TreeNode k = new TreeNode(7);
        TreeNode m = new TreeNode(4);
        TreeNode p = new TreeNode(5,
                                new TreeNode(6),
                                new TreeNode(2,
                                        k, m));
        TreeNode q = new TreeNode(1,
                                new TreeNode(0),
                                new TreeNode(8));
        TreeNode node = new TreeNode(3, p, q);
        System.out.println(lowestCommonAncestor(node, k, m).val);
    }

    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root.equals(p) || root.equals(q)) {
            return root;
        }
        TreeNode l = lowestCommonAncestor(root.left, p, q);
        TreeNode r = lowestCommonAncestor(root.right, p, q);
        if (l != null && r != null) {
            return root;
        } else if (l == null) {
            return r;
        } else if (r == null) {
            return l;
        } else {
            return null;
        }
    }


}
