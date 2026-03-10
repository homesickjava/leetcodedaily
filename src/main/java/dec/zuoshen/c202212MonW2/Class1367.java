package dec.zuoshen.c202212MonW2;

import common.ListNode;
import common.TreeNode;

public class Class1367 {

    public static void main(String[] args) {
        //[4,2,2,null,2,2,null,1,null,6,2,null,null,null,null,1,8]
        TreeNode root = new TreeNode(4, new TreeNode(2, null, new TreeNode(2, new TreeNode(2), null)), new TreeNode(2, new TreeNode(2, new TreeNode(6), new TreeNode(2, new TreeNode(1), new TreeNode(8))), null));
//        TreeNode root = new TreeNode(1, new TreeNode(4, null, new TreeNode(2, new TreeNode(1), null)), new TreeNode(4, new TreeNode(2, new TreeNode(6), new TreeNode(8, new TreeNode(1), new TreeNode(3))), null));
        ListNode head = new ListNode(4, new ListNode(2, new ListNode(8)));
        System.out.println(isSubPath(head, root));
    }

    public static boolean isSubPath(ListNode head, TreeNode root) {
        int n = 0;
        ListNode node = head;
        while (node != null) {
            n++;
            node = node.next;
        }
        int[] arr = new int[n];
        n = 0;
        while (head != null) {
            arr[n++] = head.val;
            head = head.next;
        }
        int[] next = getNextArray(arr);
        return dfs(root, arr, 0, next);
    }

    public static boolean dfs(TreeNode root, int[] arr, int arrIdx, int next[]) {
        if (arrIdx == arr.length) return true;
        if (root == null) return false;
        while (arrIdx >= 0 && root.val != arr[arrIdx]) {
            arrIdx = next[arrIdx];
        }
        return dfs(root.left, arr, arrIdx + 1, next) ||
                dfs(root.right, arr, arrIdx + 1, next);
    }

    public static int[] getNextArray(int[] arr) {
        if (arr.length == 1) {
            return new int[]{-1};
        }
        int next[] = new int[arr.length];
        next[0] = -1;
        next[1] = 0;
        int i = 2;
        int cn = 0;
        while (i < arr.length) {
            if (arr[i - 1] == arr[cn]) {
                next[i++] = ++cn;
            } else if (cn > 0) {
                cn = next[cn];
            } else {
                next[i++] = 0;
            }
        }
        return next;
    }
}
