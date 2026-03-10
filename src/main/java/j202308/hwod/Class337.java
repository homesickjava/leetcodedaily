package j202308.hwod;

import common.TreeNode;

public class Class337 {

    public static void main(String[] args) {

    }

    static int max = 0;
    public static int rob(TreeNode root) {
        if (root != null) max = root.val;
        return 0;
    }

    public static int getRoot(TreeNode root) {
        if (root.left != null) {
            if (root.left.left != null) {
                max += getRoot(root.left.left);
            }
            if (root.left.right != null) {
                max += getRoot(root.left.right);
            }
        }
        return 0;
    }
}
