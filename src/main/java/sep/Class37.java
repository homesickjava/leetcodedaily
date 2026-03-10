package sep;

import java.util.LinkedList;
import java.util.Queue;

public class Class37 {

    public static void main(String[] args) {
        TreeNode n1 = new TreeNode(1);
        TreeNode n2 = new TreeNode(2);
        TreeNode n3 = new TreeNode(3);
        TreeNode n4 = new TreeNode(4);
        TreeNode n5 = new TreeNode(5);
        n1.left = n2;
        n1.right = n3;
        n3.left = n4;
        n3.right = n5;
        System.out.println(serialize(n1));
        String data = "1,2,3,null,null,4,5";
        TreeNode n = deserialize(data);
        System.out.println(n.val);
    }

    public static String serialize(TreeNode root) {
        StringBuilder ans = new StringBuilder();
        pres(root, ans);
        return ans.toString();
    }

    public static TreeNode deserialize(String data) {
        if (data == null || data.length() == 0) {
            return null;
        }
        String[] arr = data.split(",");
        Queue<String> queue = new LinkedList<>();
        for (String s : arr)
            queue.add(s);
        return preb(queue);
    }


    public static void pres(TreeNode head, StringBuilder ans) {
        if (head == null) {
            ans.append("null").append(",");
        } else {
            ans.append(String.valueOf(head.val)).append(",");
            pres(head.left, ans);
            pres(head.right, ans);
        }
    }

    public static TreeNode preb(Queue<String> prelist) {
        String value = prelist.poll();
        if (value == null || "null".equals(value)) {
            return null;
        }
        TreeNode head = new TreeNode(Integer.valueOf(value));
        head.left = preb(prelist);
        head.right = preb(prelist);
        return head;
    }
}
