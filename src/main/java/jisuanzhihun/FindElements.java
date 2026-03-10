package jisuanzhihun;

import common.TreeNode;

import java.util.*;

class FindElements {

    public static void main(String[] args) {
        TreeNode root = new TreeNode();
        root.val = -1;
        root.right = new TreeNode();
        root.right.val = -1;
        FindElements fe = new FindElements(root);
        System.out.println(fe.find(1));
        System.out.println(fe.find(2));
    }

    Set<Integer> container = new TreeSet<>();
    public FindElements(TreeNode root) {
        dfs(root, 0);
    }

    public void dfs(TreeNode root, int val) {
        if (root == null) return;
        root.val = val;
        container.add(val);
        dfs(root.left, val * 2 + 1);
        dfs(root.right, val * 2 + 2);
    }

    public boolean find(int target) {
        return container.contains(target);
    }
}
