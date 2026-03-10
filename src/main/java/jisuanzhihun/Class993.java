package jisuanzhihun;

import common.TreeNode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Class993 {

    public static void main(String[] args) {

    }

    public static boolean isCousins(TreeNode root, int x, int y) {
        TreeNode head = root;
        if (head == null) return true;
        if (head.val == x) level.add(new int[]{0, 0});
        if (head.val == y) level.add(new int[]{1, 0});
        while (head.left != null || head.right != null) {
            if (head.left != null) {
                int lh = left(head.left, 1, x, y);
            }
            if (head.right != null) {
                int rh = left(head.right, 1, x, y);
            }
        }
        return false;
    }

    static List<int[]> level = new ArrayList();

    public static int left(TreeNode node, int height, int x, int y) {
        if (node.left != null) {
            ++height;
            if (node.left.val == x) {
                level.add(new int[]{0, height});
            } else if (node.left.val == y) {
                level.add(new int[]{1, height});
            }
            if (level.size() == 2) return height;
            else return left(node.left, height, x, y);
        }
        return height;
    }

    public static int right(TreeNode node, int height, int x, int y) {
        if (node.right != null) {
            ++height;
            if (node.right.val == x) {
                level.add(new int[]{0, height});
            } else if (node.right.val == y) {
                level.add(new int[]{1, height});
            }
            if (level.size() == 2) return height;
            else return right(node.right, height, x, y);
        }
        return height;
    }
}
