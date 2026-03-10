package jisuanzhihun;

import common.TreeNode;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Class235 {

    public static void main(String[] args) {

    }

    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        List<TreeNode> p1 = new ArrayList<>();
        List<TreeNode> p2 = new ArrayList<>();
        boolean f1 = false, f2 = false;
        Stack<TreeNode> stack = new Stack<>();
        stack.add(root);
        while (!stack.isEmpty()) {
            TreeNode cur = stack.pop();
            if (f1 && f2) {
                for (int i = p1.size() - 1; i >= 0 ; i--) {
                    int lval = p1.get(i).val;
                    for (int j = p2.size() - 1; j >= 0 ; j--) {
                        int rval = p2.get(j).val;
                        if (lval == rval) {
                            return p2.get(j);
                        }
                    }
                }
            }
            if (cur.val == p.val) {
                f1 = true;
            } else if (cur.val == q.val) {
                f2 = true;
            } else {
                if (!f1) p1.add(cur);
                if (!f2) p2.add(cur);
            }
            if (cur.left != null) stack.add(cur.left);
            if (cur.right != null) stack.add(cur.right);
        }
        return null;
    }

}
