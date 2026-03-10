package oct;

import common.TreeNextNode;

import java.util.*;

public class Class116 {

    public static void main(String[] args) {
        TreeNextNode node = new TreeNextNode(1, new TreeNextNode(2, new TreeNextNode(4, new TreeNextNode(8), new TreeNextNode(9), null), new TreeNextNode(5, new TreeNextNode(10), new TreeNextNode(11), null) ,null), new TreeNextNode(3, new TreeNextNode(6, new TreeNextNode(12), new TreeNextNode(13), null), new TreeNextNode(7, new TreeNextNode(14), new TreeNextNode(15), null), null), null);
//        TreeNextNode node = new TreeNextNode(1, new TreeNextNode(2, new TreeNextNode(3, new TreeNextNode(4, new TreeNextNode(5), null, null), null, null), null, null), null, null);
        TreeNextNode ans = connect(node);
        System.out.println(ans.val);
    }

    public static TreeNextNode connect(TreeNextNode root) {
        if (root == null) {
            return null;
        }
        Queue<TreeNextNode> queue = new LinkedList<>();
        Queue<TreeNextNode> queue2 = new LinkedList<>();
        queue.add(root);
        process(queue, queue2);
        return root;
    }

    public static void process(Queue<TreeNextNode> queue, Queue<TreeNextNode> queue2) {
        if (!queue.isEmpty()) {
            TreeNextNode last = queue.peek();
            while (!queue.isEmpty()) {
                TreeNextNode cur = queue.poll();
                if (cur.left != null) {
                    queue2.add(cur.left);
                }
                if (cur.right != null) {
                    queue2.add(cur.right);
                }
                if (last != null && !last.equals(cur)) {
                    last.next = cur;
                    last = cur;
                }
                if (queue.isEmpty()) {
                    queue.addAll(queue2);
                    queue2.clear();
                    process(queue, queue2);
                }
            }
        }
    }

    public static TreeNextNode connect3(TreeNextNode root) {
        if (root == null) {
            return null;
        }
        Queue<TreeNextNode> queue = new LinkedList<>();
        queue.add(root);
        TreeNextNode last = null;
        int h = 1;
        int count = 1;
        while (!queue.isEmpty()) {
            TreeNextNode cur = queue.poll();
            if (count != h && count < Math.pow(2, h) - 1) {
                last = cur;
            } else {
                h++;
                last = null;
            }
            if (last != null) {
                last.next = cur;
            }
            if (cur.left != null) {
                queue.add(cur.left);
                count++;
            }
            if (cur.right != null) {
                queue.add(cur.right);
                count++;
            }
        }
        return root;
    }


    public static TreeNextNode connect2(TreeNextNode root) {
        int size = 0;
        if (root == null) {
            return null;
        }
        TreeNextNode node = root;
        while (node != null) {
            size++;
            node = node.left;
        }
        int len = 0;
        for (int i = 0; i < size; i++) {
            len += Math.pow(2, i);
        }
        TreeNextNode[] arr = new TreeNextNode[len + 1];
        int idx = 1;
        TreeNextNode head = root;
        Queue<TreeNextNode> queue = new LinkedList<>();
        queue.add(head);
        while (!queue.isEmpty()) {
            TreeNextNode cur = queue.poll();
            if (arr[idx] == null)
                arr[idx] = cur;
            if ((idx << 1|1) < arr.length && arr[idx << 1] == null) {
                arr[idx << 1] = cur.left;
                arr[idx << 1 | 1] = cur.right;
                idx++;
                queue.add(cur.left);
                queue.add(cur.right);
            }
        }
        int h = 1;
        for (int i = 1; (i << 1|1) < arr.length; i++) {
            arr[i << 1].next = arr[i << 1|1];
            if (i >= 2 && Integer.toBinaryString(i).indexOf("0")>=0) {
                arr[i << 1|1].next = arr[(i + 1) << 1];
            }
        }
        return arr[1];
    }


}
