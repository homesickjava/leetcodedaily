package lc202408.ximenzi;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Tree2List {


    public static void sumArr(int[] arr, int target) {
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                if (i != j && arr[i] + arr[j] == target) {
                    list.add(i);
                    list.add(j);
                }
            }
        }
    }


    //求矩阵行列式
    public static int solution(int[][] m) {
        // 在这?写代码
        return -1;
    }








    public class Node {
        public int value;
        public Node[] childNodes;

        public Node(int value, Node[] childNodes) {
            this.value = value;
            this.childNodes = childNodes;
        }
    }

    public int[] solution(Node root) {
        List<Integer> list = new ArrayList<>();
        Stack<Node> stack = new Stack<>();
        stack.add(root);
        int n = 0;
        while (!stack.isEmpty()) {
            Node cur = stack.pop();
            if (cur != null) {
                n++;
                list.add(cur.value);
                Node[] nodes = root.childNodes;
                for (Node node : nodes) {
                    stack.add(node);
                }
            }
        }
        return list.stream().mapToInt(i -> i).toArray();
    }
}