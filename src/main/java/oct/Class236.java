package oct;

import common.TreeNode;

import java.util.HashSet;
import java.util.Set;

public class Class236 {

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        Set<TreeNode> preSet = new HashSet<>();
        Set<TreeNode> postSet = new HashSet<>();
        preSet(root, p, preSet);
        postSet(root, q, postSet);
        preSet.retainAll(postSet);
        return null;
    }

    public void preSet(TreeNode root, TreeNode p, Set<TreeNode> preSet) {
        if (root == null) {
            return;
        }
        if (root.equals(p)) {
            return;
        }
        preSet.add(root);
        preSet(root.left, p, preSet);
        preSet(root.right, p, preSet);
    }

    public void postSet(TreeNode root, TreeNode q, Set<TreeNode> postSet) {
        if (root == null) {
            return;
        }
        if (root.equals(q)) {
            return;
        }
        preSet(root.left, q, postSet);
        preSet(root.right, q, postSet);
        postSet.add(root);
    }

}
