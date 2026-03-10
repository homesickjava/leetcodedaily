package august.daily;

import java.util.*;

public class Class662 {

    public static void main(String[] args) {
        TreeNode n1 = new TreeNode(1);
        TreeNode n2 = new TreeNode(2);
        TreeNode n3 = new TreeNode(3);
        TreeNode n5 = new TreeNode(5);
        TreeNode n3_ = new TreeNode(3);
        TreeNode n9 = new TreeNode(9);
        n1.left = n3;
        n1.right = n2;
        n3.left = n5;
        n3.right = n3_;
        n2.right = n9;
//        System.out.println(widthOfBinaryTree(n1));
    }

    /*
    public static int widthOfBinaryTree(TreeNode root) {
        int res = 0;
        List<Map.Entry<TreeNode, Integer>> list = new ArrayList<Map.Entry<TreeNode, Integer>>();
        list.add(Map.entry(root, 1));
        while (!list.isEmpty()) {
            List<Map.Entry<TreeNode, Integer>> tmp = new ArrayList<Map.Entry<TreeNode, Integer>>();
            for (Map.Entry<TreeNode, Integer> entry : list) {
                TreeNode node = entry.getKey();
                int index = entry.getValue();
                if (node.left != null) {
                    tmp.add(Map.entry(node.left, index << 1));
                }
                if (node.right != null) {
                    tmp.add(Map.entry(node.right, index << 1|1));
                }
                res = Math.max(res, list.get(list.size() - 1).getValue() - list.get(0).getValue() + 1);
            }
            list = tmp;
        }
        return res;
    }
    */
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
