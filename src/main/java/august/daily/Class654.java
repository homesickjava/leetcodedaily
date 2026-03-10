package august.daily;


import java.util.LinkedList;
import java.util.Queue;

public class Class654 {

    public static void main(String[] args) {
        Class654 obj = new Class654();
        int nums[] = new int[]{3,2,1};
        TreeNode ans = obj.constructMaximumBinaryTree(nums);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(ans);
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (node == null) {
                System.out.println("null");
            } else {
                System.out.println(node.val);
                if (!(node.left == null && node.right == null)) {
                    queue.add(node.left);
                    queue.add(node.right);
                }
            }
        }
    }

    public TreeNode constructMaximumBinaryTree(int[] nums) {
        int l = 0;
        int r = nums.length - 1;
        return build(nums, l, r);
    }

    public TreeNode build(int nums[], int l, int r) {
        if (l == r) {
            return new TreeNode(nums[l]);
        }
        TreeNode node = null;
        if (l < r) {
            int max = getMax(nums, l, r);
            node = new TreeNode(nums[max]);
            node.left = build(nums, l, max - 1);
            node.right = build(nums, max + 1, r);
        }
        return node;
    }

    public int getMax(int[] arr, int l, int r) {
        int max = 0;
        int ans = 0;
        for (int i = l; i <= r; i++) {
            max = Math.max(max, arr[i]);
            if (max == arr[i]) {
                ans = i;
            }
        }
        return ans;
    }


    static class TreeNode {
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
}
