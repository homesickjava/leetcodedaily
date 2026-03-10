package august.daily;

import java.util.*;

public class Class655 {

    public static void main(String[] args) {
        Class655 obj = new Class655();
//        TreeNode n1 = new TreeNode(1, new TreeNode(2, null, null), null);
        TreeNode n1 = new TreeNode(1);
        List<List<String>> list = printTree(n1);
        for (List<String> li : list) {
            for (String s : li) {
                System.out.print("\"" + s  +"\"");
            }
            System.out.println();
        }
    }

    public static String[][] iterTree(TreeNode root, int height, String[][]res, int i, int n1, int n2) {
        Stack<TreeNode> stack = new Stack<>();
        stack.add(root);
        while (!stack.isEmpty()) {
            TreeNode cur = stack.pop();
            res[n1][n2] = String.valueOf(cur.val);
            if (root.left != null) {
                iterTree(root.left, height, res, i + 1, n1 + 1, n2 - (int) Math.pow(2, height - n1 - 1));
            }
            if (root.right != null) {
                iterTree(root.right, height, res, i + 1, n1 + 1, n2 + (int) Math.pow(2, height - n1 - 1));
            }
        }
        return res;
    }

    public static List<List<String>> printTree(TreeNode root) {
        if (root == null)
            return null;
        int height = getHeight(root, 0);
        int r = height + 1;
        int c = (int)Math.pow(2, height + 1) - 1;
        String res[][] = new String[r][c];
        for (int i = 0; i < res.length; i++) {
            for (int j = 0; j < res[0].length; j++) {
                res[i][j] = "";
            }
        }
        res = iterTree(root, height, res, 0, 0, (res[0].length - 1) >> 1);
        List<List<String>> ans = new ArrayList<>();
        for (int k = 0; k < res.length; k++) {
            List<String> list = new ArrayList<>();
            for (int l = 0; l < res[0].length; l++) {
                list.add(res[k][l]);
            }
            ans.add(list);
        }
        return ans;
    }

    static int h = 0;
    public static int getHeight(TreeNode node, int height) {
        if (node == null) {
            return height;
        }
        getHeight(node.left, height + 1);
        getHeight(node.right, height + 1);
        h = Math.max(h, height);
        return h;
    }

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }
}
