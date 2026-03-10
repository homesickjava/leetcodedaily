package lc2025.lc202503;

import common.TreeNode;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Class102 {

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1, new TreeNode(2), null);
        List<List<Integer>> res = levelOrder(root);
        System.out.println(res);
    }

    public static List<List<Integer>> levelOrder(TreeNode root) {
        LinkedList<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> level = new ArrayList<>();
        LinkedList<TreeNode> nextq = new LinkedList<>();
        while (!queue.isEmpty()) {
            TreeNode cur = queue.pollFirst();
            if (cur != null) {
                level.add(cur.val);
                nextq.add(cur.left);
                nextq.add(cur.right);
            }
            if (queue.isEmpty()) {
                res.add(level);
                level = new ArrayList<>();
                queue.addAll(nextq);
                nextq.clear();
            }
        }
        res.remove(res.size() - 1);
        return res;
    }
}
