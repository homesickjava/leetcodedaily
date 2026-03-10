package july.daily;

import java.util.*;

public class Class1161 {

    public static void main(String[] args) {
        TreeNode node1 = new TreeNode(63909);
        TreeNode node2 = new TreeNode(43838);
        TreeNode node22 = new TreeNode(4549);
        TreeNode node31 = new TreeNode(-31714);
        TreeNode node32 = new TreeNode(-99701);
        TreeNode node33 = new TreeNode(-96320);
        TreeNode node34 = new TreeNode(88666);
        TreeNode node41 = new TreeNode(75152);
        TreeNode node42 = new TreeNode(-14750);
        TreeNode node43 = new TreeNode(-12671);
        TreeNode node44 = new TreeNode(60405);
        TreeNode node45 = new TreeNode(29388);
        TreeNode node51 = new TreeNode(-83674);
        TreeNode node52 = new TreeNode(-83490);
        TreeNode node53 = new TreeNode(-49913);
        TreeNode node54 = new TreeNode(86188);
        TreeNode node55 = new TreeNode(84455);
        TreeNode node61 = new TreeNode(-36061);
        TreeNode node62 = new TreeNode(91438);
        TreeNode node71 = new TreeNode(-75550);
        node1.left = node2;
        node1.right = node22;
        node2.left = node31;
        node2.right = node32;
        node22.left = node33;
        node22.right = node34;
        node31.left = node41;
        node31.right = node42;
        node32.left = node43;
        node32.right = node44;
        node33.right = node45;
        node41.right = node51;
        node43.left = node52;
        node44.left = node53;
        node44.right = node54;
        node45.left = node55;
        node55.left = node61;
        node55.right = node62;
        node61.left = node71;
        System.out.println(maxLevelSum(node1));
    }

    public static int maxLevelSum(TreeNode root) {
        if (root == null) {
            return 0;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        Queue<TreeNode> queue2 = new LinkedList<>();
        queue.add(root);
        int max = root.val;
        Set<Integer> maxLevel = new TreeSet<>();
        int level = 0;
        while (!queue.isEmpty()) {
            int sum = 0;
            TreeNode node = queue.poll();
            sum += node.val;
            queue2.add(node);
            while (!queue.isEmpty()) {
                TreeNode nodei = queue.poll();
                sum += nodei.val;
                queue2.add(nodei);
            }
            level++;
            if (sum == max) {
                maxLevel.add(level);
            } else if (sum > max) {
                if (maxLevel.size() > 0)
                    maxLevel.clear();
                maxLevel.add(level);
            }
            max = Math.max(max, sum);
            while (!queue2.isEmpty()) {
                TreeNode node2 = queue2.poll();
                if (node2.left != null)
                    queue.add(node2.left);
                if (node2.right != null)
                    queue.add(node2.right);
            }
        }
        for (int k : maxLevel)
            return k;
        return 0;
    }

}
