package oct;

import common.TreeNode;

import java.util.*;

public class Race10304 {

    public static void main(String[] args) {
        Race10304 obj = new Race10304();
        TreeNode node = new TreeNode(5, new TreeNode(8, new TreeNode(2, new TreeNode(4), new TreeNode(6)), new TreeNode(1)), new TreeNode(9, new TreeNode(3), new TreeNode(7)));
        int querys[] = new int[]{3,2,4,8};
        int ans[] = obj.treeQueries(node, querys);
        System.out.println(ans.length);
    }

    public int[] treeQueries(TreeNode root, int[] queries) {
        int[] h = new int[100001], ans = new int[100001], result = new int[queries.length];
        treeQueries(h, root);
        treeQueries(root, 0, 0, h, ans);
        for (int i = 0; i < queries.length; i++) {
            result[i] = ans[queries[i]];
        }
        return result;
    }

    private int treeQueries(int[] h, TreeNode root) {
        return root == null ? 0 : (h[root.val] = 1 + Math.max(treeQueries(h, root.left), treeQueries(h, root.right)));
    }

    private void treeQueries(TreeNode root, int max, int l, int[] h, int[] ans) {
        if (root != null) {
            ans[root.val] = Math.max(max, l - 1);
            treeQueries(root.left, Math.max(max, root.right == null ? 0 : l + h[root.right.val]), l + 1, h, ans);
            treeQueries(root.right, Math.max(max, root.left == null ? 0 : l + h[root.left.val]), l + 1, h, ans);
        }
    }


    public int[] treeQueries2(TreeNode root, int[] queries) {
        getMaxH(root, 0);
        process(root, h);
        Stack<TreeNode> stack = new Stack<>();
        stack.add(root);
        int ans[] = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int que = queries[i];
            if (que == root.val) {
                ans[i] = 0;
                continue;
            }
            while (!stack.isEmpty()) {
                TreeNode cur = stack.pop();
                if (cur.val == que) {
                    if (!mainLink.containsKey(cur)) {
                        ans[i] = h;
                    } else {
                        ans[i] = h - mainLink.get(cur);
                    }
                }
                stack.add(cur.left);
                stack.add(cur.right);
            }
        }
        return ans;
    }

    Map<TreeNode, int[]> map = new HashMap<>();
    Map<TreeNode, Integer> mainLink = new HashMap<>();
    int h = 1;
    public void getMaxH(TreeNode node, int height) {
        if (node == null) {
            h = Math.max(h, height);
            return;
        }
        getMaxH(node.left, height + 1);
        getMaxH(node.right, height + 1);
    }

    public int process(TreeNode node, int height) {
        if (node == null){
            return Math.max(h, height);
        }
        int H[] = new int[2];
        H[0] = process(node.left, height - 1);
        H[1] = process(node.right, height - 1);
        map.put(node, H);
        return H[1];
    }
}
