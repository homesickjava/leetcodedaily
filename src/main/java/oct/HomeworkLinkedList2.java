package oct;

import java.util.Stack;

public class HomeworkLinkedList2 {

    public static void main(String[] args) {

    }

    public boolean isParalle(TreeNode head) {
        if (head == null) {
            return true;
        }
        TreeNode node = head;
        Stack<TreeNode> stack = new Stack<>();
        while (node != null) {
            stack.add(node);
            node = node.next;
        }
        boolean ans = true;
        while (!stack.isEmpty() && head != null) {
            if (head.val != stack.pop().val) {
                return false;
            }
            head = head.next;
        }
        return ans;
    }


    static class TreeNode {
        int val;
        TreeNode next;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode next) {
            this.val = val;
            this.next = next;
        }
    }
}
