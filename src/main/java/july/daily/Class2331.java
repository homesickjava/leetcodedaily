package july.daily;

public class Class2331 {

    public static void main(String[] args) {
        Class2331 obj = new Class2331();
        TreeNode0713 node2 = new TreeNode0713(2);
        TreeNode0713 node1 = new TreeNode0713(1);
        TreeNode0713 node3 = new TreeNode0713(3);
        TreeNode0713 node0 = new TreeNode0713(0);
        TreeNode0713 node1_ = new TreeNode0713(1);
        node2.left = node1;
        node2.right = node3;
        node3.left = node0;
        node3.right = node1_;
        System.out.println(obj.evaluateTree(node0));
    }

    public boolean evaluateTree(TreeNode0713 root) {
        if (root == null) {
            return false;
        }
        int val = root.val;
        if (val == 1 || val == 0) {
            return transfer(val);
        } else {
            boolean left = evaluateTree(root.left);
            boolean right = evaluateTree(root.right);
            return val == 2 ? (left || right) : (left && right);
        }
    }

    public boolean transfer(int i) {
        return  i == 1 ? true : false;
    }
}

class TreeNode0713 {
    int val;
    TreeNode0713 left;
    TreeNode0713 right;
    TreeNode0713() {}
    TreeNode0713(int val) { this.val = val; }
    TreeNode0713(int val, TreeNode0713 left, TreeNode0713 right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}