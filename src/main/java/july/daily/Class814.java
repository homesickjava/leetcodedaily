package july.daily;

public class Class814 {

    public static void main(String[] args) {
        TreeNode node1 = new TreeNode(1);
        TreeNode node0 = new TreeNode(0);
        TreeNode node1_2 = new TreeNode(1);
        TreeNode node1_3 = new TreeNode(1);
        TreeNode node0_2 = new TreeNode(0);
        TreeNode node0_3 = new TreeNode(0);
        TreeNode node0_4 = new TreeNode(0);
        node1.left = node0;
        node1.right = node1_2;
        node0.left = node0_2;
        node0.right = node0_3;
        node1_2.left = node0_4;
        node1_2.right = node1_3;
        TreeNode node = pruneTree(node1);
    }

    public static TreeNode pruneTree(TreeNode root) {
        dfs(root);
        return root;
    }

    static TreeNode parent = null;
    public static void dfs(TreeNode root) {
        if (root == null)
            return;
        if (process(root)) {
            System.out.println(root.val);
        }
        dfs(root.left);
        dfs(root.right);
    }

    public static boolean process(TreeNode node) {
        boolean ans = true;
        if (node == null)
            ans = false;
        if (node != null && node.val == 1 && !process(node.left))
            ans = false;
        if (ans)
            node.left = null;
        if (node != null && node.val == 1 && !process(node.right))
            ans = false;
        if (ans)
            node.right = null;
        return ans;
    }
}


class TreeNode {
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
