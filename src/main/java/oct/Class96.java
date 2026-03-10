package oct;

import common.TreeNode;

import java.util.ArrayList;
import java.util.List;

public class Class96 {

    public int numTrees(int n) {
        if (n == 0 || n == 1 || n == 2) {
            return n;
        }
        int ans = 0;
        List<Integer> left = new ArrayList<>();
        List<Integer> right = new ArrayList<>();
        TreeNode head = null;
        for (int i = 1; i <= n; i++) {
            if (head == null) {
                head = new TreeNode(i);
            } else {
                for (int j = 1; j <= n; j++) {
                    if (j < i) {
                        left.add(j);
                    }
                    if (j > i) {
                        right.add(j);
                    }
                }
            }
        }
        return ans;
    }
}
