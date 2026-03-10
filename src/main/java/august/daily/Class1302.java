package august.daily;


public class Class1302 {

    public static void main(String[] args) {
        TreeNode1302 node1 = new TreeNode1302(1);
        TreeNode1302 node2 = new TreeNode1302(2);
        TreeNode1302 node3 = new TreeNode1302(3);
        TreeNode1302 node4 = new TreeNode1302(4);
        TreeNode1302 node5 = new TreeNode1302(5);
        TreeNode1302 node6 = new TreeNode1302(6);
        TreeNode1302 node7 = new TreeNode1302(7);
        TreeNode1302 node8 = new TreeNode1302(8);
        node1.left = node2;
        node1.right = node3;
        node2.left = node4;
        node2.right = node5;
        node3.right = node6;
        node4.left = node7;
        node6.right = node8;

        Class1302 obj = new Class1302();
        System.out.println(obj.deepestLeavesSum(node1));
    }

    public int deepestLeavesSum(TreeNode1302 root) {
        dfs(root, 0);
        return ans;
    }

    int ans = 0;
    int height = 0;
    public void dfs(TreeNode1302 node, int level) {
        if (node == null) {
            return;
        }
        if (level > height) {
            height = level;
            ans = node.val;
        } else if (level == height) {
            ans += node.val;
        }
        dfs(node.left, level + 1);
        dfs(node.right, level + 1);
    }


}


class TreeNode1302 {
    int val;
    TreeNode1302 left;
    TreeNode1302 right;
    TreeNode1302() {}
    TreeNode1302(int val) { this.val = val; }
    TreeNode1302(int val, TreeNode1302 left, TreeNode1302 right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}