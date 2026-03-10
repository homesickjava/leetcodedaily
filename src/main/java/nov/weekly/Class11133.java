package nov.weekly;

import common.TreeNode;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class Class11133 {

    public static void main(String[] args) {
        Class11133 obj = new Class11133();
        TreeNode node = new TreeNode(1, new TreeNode(4,
                                                    new TreeNode(7), new TreeNode(6)),
                                            new TreeNode(3,
                                                    new TreeNode(8, new TreeNode(9), null),
                                                    new TreeNode(5, new TreeNode(10), null)));
        System.out.println(obj.minimumOperations(node));
    }


    public int minimumOperations(TreeNode root) {
        dfs(root, 0);
        int n = count;
        TreeNode[] arr = new TreeNode[n + 1];
        Stack<TreeNode> stack = new Stack<>();
        stack.add(root);
        int index = 1;
        int ans = 0;
        while (!stack.isEmpty()) {
            TreeNode cur = stack.pop();
            arr[index++] = cur;
            if (cur != null) {
                stack.add(cur.left);
                stack.add(cur.right);
            }
        }
        int p = 1;
        int l = 0, r = 0;
        while (l <= r && r <= n) {
            l = p << 1;
            r = p << 1|1;
            while (l <= r) {
                if (arr[l].val > arr[r].val) {
                    ans++;
                }
                l++;
                r--;
            }
            l = l << 1;
            r = r << 1|1;
        }
        return ans;
    }




    Map<TreeNode, Integer> map = new HashMap<>();
    int count = 0;
    public void dfs(TreeNode root, int height) {
        if (root == null) {
            count++;
            return;
        }
        map.put(root, height);
        count++;
        if (root != null) {
            dfs(root.left, height + 1);
            dfs(root.right, height + 1);
        }
    }

}
