package jisuanzhihun;

import common.TreeNode;

import java.util.Map;
import java.util.TreeMap;

public class Class889 {

    public static void main(String[] args) {
        int[] preorder = new int[]{2,1};
        int[] postorder = new int[]{1,2};
        TreeNode head = constructFromPrePost(preorder, postorder);
        System.out.println(head);
    }

    public static TreeNode constructFromPrePost(int[] preorder, int[] postorder) {
        int N = preorder.length;
        if (N == 0) return null;
        if (N == 1) return new TreeNode(preorder[0]);
        Map<Integer, Integer> postMap = new TreeMap<>();
        for (int i = 0; i < N; i++) {
            postMap.put(postorder[i], i);
        }
        return help(preorder, postorder,
                0, N - 1, 0, N - 1,
                postMap);
    }

    public static TreeNode help(int[] preorder, int[] postorder,
                                int preLeft, int preRight, int postLeft, int postRight,
                                Map<Integer, Integer> postMap) {
        int N = preorder.length;
        if (N <= 0) return null;

        TreeNode head = new TreeNode(preorder[preLeft]);
        if (N == 1) return head;
        else if (N == 2) {
            head.left = new TreeNode(preorder[preLeft + 1]);
            return head;
        }
        int leftVal = Integer.MIN_VALUE;
        int postLR = Integer.MIN_VALUE;
        if (preLeft + 1 <= preRight) {
            leftVal = preorder[preLeft + 1];
            postLR = postMap.get(leftVal);
        }
        int preLL = preLeft + 1;
        int postLL = postLeft;
        int preLR = postLR - postLL + preLL;
        int preRL = preLR + 1, preRR = preRight;
        int postRR = postRight - 1;
        int postRL = - preRR + preRL + postRR;
        if (preLL >= 0 && preLR >= preLL && postLL >= 0 && postLR >= postLL) {
            head.left = help(preorder, postorder, preLL, preLR, postLL, postLR, postMap);
        }
        if (1 + (preLR - preLL + 1) == N) { //只有左子树
            return head;
        } else { //也有右子树
            if (preRL >= 0 && preRR >= preRL && postRL >= 0 && postRR >= postRL) {
                head.right = help(preorder, postorder, preRL, preRR, postRL, postRR, postMap);
            }
        }
        return head;
    }

}
