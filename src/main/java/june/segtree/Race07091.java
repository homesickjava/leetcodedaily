package june.segtree;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

public class Race07091 {


    public boolean evaluateTree(TreeNode0709 root) {
        Map<Integer, Boolean> map1 = new HashMap<>();
        map1.put(0, false);
        map1.put(1, true);

        Queue<TreeNode0709> queue = new LinkedList<>();
        TreeNode0709 cur = root;
        queue.add(cur);
        while (cur != null) {
            queue.add(cur.left);
            queue.add(cur.right);
            cur = cur.left;

        }
        queue.add(root);
        boolean ans = false;
        while (!queue.isEmpty()) {
            TreeNode0709 node = queue.poll();
            TreeNode0709 left = node.left;
            TreeNode0709 right = node.right;
            if (left == null && right == null) {
                //node是叶子节点
                ans = map1.get(node.val);
            } else {
                //node不是叶子节点
                int opt = node.val;
                if (opt == 2)
                    ans = map1.get(left.val) || map1.get(right.val);
                else
                    ans = map1.get(left.val) && map1.get(right.val);
            }

        }
        return false;
    }

}


class TreeNode0709 {
    int val;
    TreeNode0709 left;
    TreeNode0709 right;
    TreeNode0709() {}
    TreeNode0709(int val) { this.val = val; }
    TreeNode0709(int val, TreeNode0709 left, TreeNode0709 right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}