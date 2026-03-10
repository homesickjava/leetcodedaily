package august.daily;



public class Class998 {

    public TreeNode insertIntoMaxTree(TreeNode root, int val) {
        if (root == null) {
            return null;
        }
        int v = root.val;
        TreeNode ans = new TreeNode();
        if (val >= v) {
            ans.val = val;
            ans.left = root;
            return ans;
        }
        return  null;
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