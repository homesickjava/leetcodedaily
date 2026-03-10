package sep;

import java.util.*;

public class Race9183 {


    public static void main(String[] args) {
        TreeNode n2 = new TreeNode(2, new TreeNode(3, new TreeNode(8, new TreeNode(41), new TreeNode(42)), new TreeNode(13, new TreeNode(43), new TreeNode(44))), new TreeNode(5, new TreeNode(21, new TreeNode(45), new TreeNode(46)), new TreeNode(34, new TreeNode(47), new TreeNode(48))));
        TreeNode ans = reverseOddLevels(n2);
        System.out.println(ans.val);
    }

    public static TreeNode reverseOddLevels(TreeNode root) {
        if (root == null) {
            return null;
        }
        TreeNode bar = root;
        return tr2list(root);
    }

    public static TreeNode tr2list(TreeNode root) {
        TreeNode head = root;
        int ans = 0;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        List<TreeNode> list = new ArrayList<>();
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (node == null) {
                continue;
            }
            list.add(node);
            ans++;
            queue.add(node.left);
            queue.add(node.right);
        }
        TreeNode[] arr = new TreeNode[list.size()];
        for (int i = 0; i < list.size(); i++) {
            arr[i] = list.get(i);
        }

        int h = 0;
        Map<Integer, List<Integer>> map = new HashMap<>();
        List<Integer> swaplist = null;
        for (int i = 1; i <= list.size(); i++) {
            int l = (int)Math.pow(2, h);
            int r = (int)Math.pow(2, h + 1) - 1;
            if (h % 2 == 0 && i >= l && i <= r) {
                if ((i << 1|1 ) <= arr.length) {
                    if (!map.containsKey(h)) {
                        swaplist = new ArrayList<>();
                        swaplist.add(i);
                        map.put(h, swaplist);
                    } else {
                        map.get(h).add(i);
                    }
                } else {
                    break;
                }
            }
            h = i == r ? h + 1 : h;
        }
        if (map.keySet() != null) {
            for (int height : map.keySet()) {
                swaplist = map.get(height);
                int left = (swaplist.get(0) << 1) - 1;
                int right = (swaplist.get(swaplist.size() - 1) << 1 | 1) - 1;
                while (left < right) {
                    swap(arr, left, right);
                    left++;
                    right--;
                }
            }
        }
        return root;
    }

    public static TreeNode[] swap(TreeNode[] arr, int left, int right) {
        int oldtemp = arr[left].val;
        int newtemp = arr[right].val;
        arr[left].val = newtemp;
        arr[right].val = oldtemp;
        return arr;
    }

    static TreeNode head = null;
    public static TreeNode reverseOddLevels2(TreeNode root) {
        if (root == null) {
            return null;
        }
        head = root;
        List<TreeNode> list = new ArrayList<>();
        Map<Integer, List<TreeNode>> map = new HashMap<>();
        map.put(0, list);
        process(root, 0, map);
        return pro2(map);
    }

    public static void process(TreeNode root, int h, Map<Integer, List<TreeNode>> map) {
        if (root == null) {
            return;
        }
        if (h % 2 != 0) {
            if (!map.containsKey(h)) {
                List<TreeNode> list = new ArrayList<>();
                list.add(root);
                map.put(h, list);
            } else {
                map.get(h).add(root);
            }
        }
        process(root.left, h + 1, map);
        process(root.right, h + 1, map);
    }

    public static TreeNode pro2(Map<Integer, List<TreeNode>> map) {
        TreeNode bar = head;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(head);
        int height = -1;
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            height++;
            if (height % 2 != 0) {
                List<TreeNode> list = map.get(height);
                if (list == null) {
                    break;
                }
                int lastidxl = list.size() - 1;
                if (node.left != null) {
                    node.left = list.get(lastidxl);
                    list.remove(lastidxl);
                }
                int lastidxr = list.size() - 1;
                if (node.right != null) {
                    node.right = list.get(lastidxr);
                    list.remove(lastidxr);
                }
            }
            if (node.left != null) {
                queue.add(node.left);
            }
            if (node.right != null) {
                queue.add(node.right);
            }
        }
        return head;
    }

}
