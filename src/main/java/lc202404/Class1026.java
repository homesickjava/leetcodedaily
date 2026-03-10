package lc202404;

import common.TreeNode;

import java.util.*;

public class Class1026 {

    public static void main(String[] args) {
        TreeNode root = new TreeNode(8,
                new TreeNode(3,
                        new TreeNode(1) , new TreeNode(6,
                                new TreeNode(4) , new TreeNode(7))),
                new TreeNode(10, null,
                        new TreeNode(14,
                                new TreeNode(13), null)));
//        TreeNode root = new TreeNode(1, null,
//                new TreeNode(2, null,
//                        new TreeNode(0, new TreeNode(3), null)));
//        TreeNode root = new TreeNode(2,
//                new TreeNode(0,
//                        new TreeNode(3, new TreeNode(4,
//                                new TreeNode(5), null), null), new TreeNode(10)),
//                new TreeNode(8,
//                        new TreeNode(7), new TreeNode(1, null, new TreeNode(6,
//                        new TreeNode(9), null))));
        System.out.println(maxAncestorDiff(root));
    }

    public static int maxAncestorDiff(TreeNode root) {
        int[] pod = new int[5000];
        Integer[] id = new Integer[5000];
        for (int i = 0; i < 5000; i++) {
            id[i] = i;
        }
        TreeNode parent = root;
        dfs(parent, pod, id);
        return ans;
    }

    static int ans = 0;
    static int idx = 0, max = 0, min = Integer.MAX_VALUE;

    public static void dfs(TreeNode p, int[] pod, Integer[] id) {
        if (p != null) {
            pod[idx] = p.val;
            max = Math.max(max, p.val);
            min = Math.min(min, p.val);
            ans = Math.max(ans, max - min);
            if (p.left != null) {
                idx++;
                dfs(p.left, pod, id);
                pod[idx] = -1;
                idx--;
                Arrays.sort(id, (a, b) -> pod[b] - pod[a]);
                max = pod[id[0]];
                while (pod[id[idx]] < 0) {
                    idx--;
                }
                min = pod[id[idx]];
            }
            if (p.right != null) {
                idx++;
                dfs(p.right, pod, id);
                pod[idx] = -1;
                idx--;
                Arrays.sort(id, (a, b) -> pod[b] - pod[a]);
                max = pod[id[0]];
                while (pod[id[idx]] < 0) {
                    idx--;
                }
                min = pod[id[idx]];
            }
        }
    }
}