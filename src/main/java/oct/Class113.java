package oct;

import common.TreeNode;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;

public class Class113 {

    public static void main(String[] args) {
        TreeNode node = new TreeNode(5, new TreeNode(4, new TreeNode(11, new TreeNode(7), new TreeNode(2)), null), new TreeNode(8, new TreeNode(13), new TreeNode(4, new TreeNode(5), new TreeNode(1))));
//        TreeNode node = new TreeNode(1, new TreeNode(2), null);
        Class113 obj = new Class113();
        List<List<Integer>> ans = obj.pathSum(node, 22);
        System.out.println(ans.size());
    }

    List<List<Integer>> ans = new ArrayList<>();
    LinkedList<Integer> list = new LinkedList<>();

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        if (root == null) {
            return ans;
        }
        dfs(root, targetSum, 0);
        return ans;
    }

    public void dfs(TreeNode root, int targetSum, int sum) {
        if (root == null) {
            return;
        }
        sum += root.val;
        list.add(root.val);
        if (root.left == null && root.right == null) {
            if (targetSum == sum) {
                ans.add(new ArrayList<>(list));
            }
        }
        dfs(root.left, targetSum, sum);
        dfs(root.right, targetSum, sum);
        list.removeLast();
    }


}
