package jisuanzhihun;


public class Class1923 {

    public static void main(String[] args) {
        int n = 5;
        int[][] paths = {{0,1,2,3,4},
                {2,3,4},
                {4,0,1,2,3}};
        System.out.println(longestCommonSubpath(n, paths));
    }

    public static int longestCommonSubpath(int n, int[][] paths) {
        int M = paths.length;
        int LEN = n;
        Node node = new Node(LEN);
        Node head = node;
        int[] cur = paths[0];
        for (int i = 0; i < cur.length; i++) {
            int idx = cur[i];
            if (node.nexts[idx] == null) {
                node.nexts[idx] = new Node(LEN);
                node.pass++;
                node = node.nexts[idx];
            }
        }
        int min = n;
        int i = 1;
        while (i < paths[0].length) {
            cur = paths[i];
            Node h = head;
            int len = 0;
            for (int j = 0; j < paths[0].length; j++) {
                while (h.nexts[paths[0][j]] != null && paths[0][j] == cur[i]) {
                    h = h.nexts[cur[i]];
                    len++;
                    i++;
                }
            }
            min = Math.min(min, len);
        }
        return min;
    }

}


 class Node {
    public int pass;
    public int end;
    public Node nexts[];

    public Node(int len) {
        pass = 0;
        end = 0;
        nexts = new Node[len];
    }
}