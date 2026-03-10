package oct;

import common.TreeNode;

import java.util.*;

public class Class272 {

    public static void main(String[] args) {
        TreeNode node = new TreeNode(4, new TreeNode(2, new TreeNode(1), new TreeNode(3)), new TreeNode(5));
        List<Integer> ans = closestKValues(node, 3.714286, 2);
        for (int i : ans)
            System.out.println(i);
    }

    public static List<Integer> closestKValues(TreeNode root, double target, int k) {
        List<Integer> ans = new ArrayList<>();
        if (root == null) {
            return null;
        }
        Stack<TreeNode> stack = new Stack<>();
        stack.add(root);
        List<Integer> list = new ArrayList<>();
        while (!stack.isEmpty()) {
            TreeNode cur = stack.pop();
            list.add(cur.val);
            if (cur.left != null)
                stack.add(cur.left);
            if (cur.right != null) {
                stack.add(cur.right);
            }
        }
        Map<Integer, Double> map = new HashMap<>();
        for (int i = 0; i < list.size(); i++) {
            map.put(list.get(i), Math.abs(list.get(i) - target));
        }
        Map<Integer, Double> finalMap = new LinkedHashMap<>();
        map.entrySet().stream()
                .sorted(Map.Entry.<Integer, Double>comparingByValue())
                .forEachOrdered(e->finalMap.put(e.getKey(), e.getValue()));
        int count = 0;
        for (Map.Entry<Integer, Double> entry : finalMap.entrySet()) {
            if (count < k) {
                ans.add(entry.getKey());
                count++;
            } else {
                break;
            }
        }
        return ans;
    }

}
