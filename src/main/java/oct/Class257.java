package oct;

import common.TreeNode;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class Class257 {

    public static void main(String[] args) {
        Class257 obj = new Class257();
        TreeNode node = new TreeNode(1);
        List<String> ans = obj.binaryTreePaths(node);
        for (String s : ans)
            System.out.println(s);
    }

    public List<String> binaryTreePaths(TreeNode root) {
        if (root == null) {
            return null;
        }
        process(root, new StringBuilder());
        return ans;
    }

    List<String> ans = new ArrayList<>();
    public void process(TreeNode node, StringBuilder sb) {
        if (node == null) {
            return;
        }
        if (node.left == null && node.right == null) {
            String str = sb.append(node.val).toString();
            ans.add(str);
            return;
        }
        sb.append(node.val).append("->");
        process(node.left, new StringBuilder(sb));
        process(node.right, new StringBuilder(sb));
    }

}
