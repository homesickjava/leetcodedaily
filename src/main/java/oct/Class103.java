package oct;

import common.TreeNode;

import java.util.*;

public class Class103 {

    public static void main(String[] args) {
        TreeNode node = new TreeNode(1, new TreeNode(2, new TreeNode(4), null), new TreeNode(3, null, new TreeNode(5)));
        List<List<Integer>> ans = zigzagLevelOrder(node);
        for (int i = 0; i < ans.size(); i++) {
            for (int k : ans.get(i)) {
                System.out.print(k + " ");
            }
            System.out.println();
        }
    }

    public static List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if (root == null) {
            return ans;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        Stack<TreeNode> stack = new Stack<>();
        queue.add(root);
        List<Integer> list = new ArrayList<>();
        boolean f = true;
        while (!queue.isEmpty() || !stack.isEmpty()) {
            TreeNode cur = null;
            if (f) {
                cur = queue.poll();
                if (cur.left != null)
                    stack.add(cur.left);
                if (cur.right != null)
                    stack.add(cur.right);
                list.add(cur.val);
                if (queue.isEmpty()) {
                    ans.add(list);
                    list = new ArrayList<>();
                    f = false;
                }
            } else {
                cur = stack.pop();
                if (cur.left != null)
                    queue.add(cur.left);
                if (cur.right != null)
                    queue.add(cur.right);
                list.add(cur.val);
                if (stack.isEmpty()) {
                    ans.add(list);
                    list = new ArrayList<>();
                    f = true;
                }
            }
        }
        return ans;
    }

}
