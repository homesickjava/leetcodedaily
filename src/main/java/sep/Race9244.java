package sep;

import java.util.*;

public class Race9244 {

    public int closeLampInTree(TreeNode root) {
        if (root == null) {
            return 0;
        }
        TreeNode head = root;
        if (root.left == null && root.right == null) {
            return root.val == 0 ? 0 : 1;
        }
        else if (root.left == null) {
            if (root.right.left == null && root.right.right == null) {
                if (root.val != root.right.val) {
                    return 1;
                } else {
                    return root.val == 0 ? 0 : 1;
                }
            } else {

            }
        }
        return -1;
    }


    public int process(TreeNode node) {

        process(node.left);
        process(node.right);
        return -1;
    }


}


