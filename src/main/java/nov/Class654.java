package nov;

import common.TreeNode;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Class654 {

    public static void main(String[] args) {
        int nums[] = new int[]{3,2,1,6,0,5};
        Class654 obj = new Class654();
        TreeNode ans = obj.constructMaximumBinaryTree(nums);
        System.out.println(ans.val);
    }

    TreeNode head = null;
    Map<TreeNode, Integer> map = new HashMap<>();
    public TreeNode constructMaximumBinaryTree(int[] nums) {
        int N = nums.length;
        Integer idx[] = new Integer[N];
        for (int i = 0; i < N; i++) {
            idx[i] = i;
        }
        Arrays.sort(idx, (a,b) -> nums[b] - nums[a]);
        TreeNode node = new TreeNode(nums[idx[0]]);
        if (head == null)
            head = node;
        int position = 1;
        map.put(node, idx[0]);
        while (position < N) {
            buildNode(node, idx, position++, nums);
        }
        return head;
    }

    public void buildNode(TreeNode head, Integer[] idx, int i, int[] nums) {
        while (head != null) {
            if (map.get(head) > idx[i]) {
                if (head.left == null) {
                    head.left = new TreeNode(nums[idx[i]]);
                    map.put(head.left, idx[i]);
                    break;
                } else {
                    head = head.left;
                }
            } else {
                if (head.right == null) {
                    head.right = new TreeNode(nums[idx[i]]);
                    map.put(head.right, idx[i]);
                    break;
                } else {
                    head = head.right;
                }
            }
        }
    }

}
