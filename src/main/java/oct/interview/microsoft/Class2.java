package oct.interview.microsoft;

import common.TreeNode;

import java.util.*;

public class Class2 {

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        List<Integer> ans = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<TreeNode>();
        queue.add(root);
        dfs(root, queue);
        return ans;
    }

    public void dfs(TreeNode root, Queue<TreeNode> queue) {

    }

}
