package sep;

public class Class669 {

    public static void main(String[] args) {
        TreeNode n1 = new TreeNode(1);
        TreeNode n0 = new TreeNode(0);
        TreeNode n2 = new TreeNode(2);
        n1.left = n0;
        n1.right = n2;
        TreeNode ans = trimBST(n1, 1, 2);
        System.out.println(ans.val);
    }

    public static TreeNode trimBST(TreeNode root, int low, int high) {
        if (root == null) {
            return null;
        }
        if (root.val < low) {
            return trimBST(root.right, low, high);
        } else if (root.val > high) {
            return trimBST(root.left, low, high);
        } else {
            root.left = trimBST(root.left, low, high);
            root.right = trimBST(root.right, low, high);
            return root;
        }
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