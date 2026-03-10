package july.tree;

import java.util.LinkedList;
import java.util.Queue;

public class Class919 {

    public static void main(String[] args) {
        TreeNode725 node1 = new TreeNode725(1);
        TreeNode725 node2 = new TreeNode725(2);
        TreeNode725 node3 = new TreeNode725(3);
        TreeNode725 node4 = new TreeNode725(4);
        TreeNode725 node5 = new TreeNode725(5);
        TreeNode725 node6 = new TreeNode725(6);
        TreeNode725 node7 = new TreeNode725(7);
        TreeNode725 node8 = new TreeNode725(8);
        TreeNode725 node9 = new TreeNode725(9);
        node1.left = node2; node1.right = node3;
        node2.left = node4;
        node2.right = node5;
        node3.left = node6;
        node3.right = node7;
        node4.left = node8;
        node4.right = node9;
        Class919 obj = new Class919(node1);
        System.out.println(obj.insert(10));
        System.out.println(obj.insert(11));
        System.out.println(obj.insert(12));

    }

    TreeNode725 root;
    TreeNode725 insertNode = null;
    Queue<TreeNode725> queue = new LinkedList<>();

    public Class919(TreeNode725 root) {
        this.root = root;
        queue.add(root);
        TreeNode725 cur;
        while (!queue.isEmpty()) {
            cur = queue.poll();
            if (cur.left != null)
                queue.add(cur.left);
            else {
                insertNode = cur;
                break;
            }
            if (cur.right != null)
                queue.add(cur.right);
            else {
                insertNode = cur;
                break;
            }
        }
    }

    public int insert(int val) {
        int ans = insertNode.val;
        if (insertNode.left == null) {
            insertNode.left = new TreeNode725(val);
            queue.add(insertNode.left);
        }
        else {
            insertNode.right = new TreeNode725(val);
            queue.add(insertNode.right);
        }
        if (insertNode.left != null && insertNode.right != null && !queue.isEmpty())
            insertNode = queue.poll();
        return ans;
    }

    public TreeNode725 get_root() {
        return root;
    }

}

class TreeNode725 {
     int val;
     TreeNode725 left;
     TreeNode725 right;
     TreeNode725() {}
     TreeNode725(int val) { this.val = val; }
     TreeNode725(int val, TreeNode725 left, TreeNode725 right) {
         this.val = val;
         this.left = left;
         this.right = right;
     }
}