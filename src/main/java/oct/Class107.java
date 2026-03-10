package oct;

import common.TreeNode;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Class107 {

    public static void main(String[] args) {
        TreeNode node = new TreeNode(3, new TreeNode(9, new TreeNode(18), new TreeNode(13)), new TreeNode(20, new TreeNode(15), new TreeNode(7)));
//        TreeNode node = new TreeNode(1);
        Class107 obj = new Class107();
        List<List<Integer>> ans = obj.levelOrderBottom(node);
        System.out.println(ans.size());
    }

    Stack<TreeNode> stack = new Stack<>();
    List<Integer> list = new ArrayList<>();
    Stack<List<Integer>> stack2 = new Stack<>();

    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if (root == null) {
            return ans;
        }
        stack.add(root);
        Stack<TreeNode> st2 = new Stack<>();
        bfs(stack, st2);
        while (!stack2.isEmpty()) {
            ans.add(stack2.pop());
        }
        return ans;
    }

    public void bfs(Stack<TreeNode> stack, Stack<TreeNode> st2) {
        TreeNode cur = null;
        while (!stack.isEmpty()) {
            cur = stack.pop();
            list.add(cur.val);
            if (cur.left != null) {
                st2.push(cur.left);
            }
            if (cur.right != null) {
                st2.push(cur.right);
            }
            if (stack.isEmpty()) {
                stack2.push(list);
                list = new ArrayList<>();
                while (!st2.isEmpty()) {
                    stack.push(st2.pop());
                }
            }
        }
    }


}
