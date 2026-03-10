package nov.weekly;

import common.TreeNode;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class C11202 {

    public List<List<Integer>> closestNodes(TreeNode root, List<Integer> queries) {
        List<List<Integer>> ans = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();
        stack.add(root);

        for (int k : queries) {
            while (!stack.isEmpty()) {
                TreeNode cur = stack.pop();
                if (k == cur.val) {
                    List<Integer> list = new ArrayList<>();
                    list.add(k);
                    list.add(k);
                    ans.add(list);
                    break;
                } else if (cur.val > k) {
                    while (cur.left.val > k) {
                        cur = cur.left;
                    }
                    int max = cur.val;
                    while (cur.right != null) {
                        cur = cur.right;
                    }
                    int min = cur.val;

                    List<Integer> list = new ArrayList<>();
                    list.add(max);
                    list.add(min);
                    ans.add(list);
                    break;
                } else {
                    stack.add(cur.left);
                }
            }
        }
        return ans;
    }


}
