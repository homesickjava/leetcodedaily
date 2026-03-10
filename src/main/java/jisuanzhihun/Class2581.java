package jisuanzhihun;

import common.MultiTreeNode;
import java.util.*;

public class Class2581 {

    public static void main(String[] args) {
        int edges[][] = new int[][]{{0,1},{2,0},{0,3},{4,2},{3,5},{6,0},{1,7},{2,8},{2,9},{4,10},{9,11},{3,12},{13,8},{14,9},{15,9},{10,16}},
                guesses[][] = {{8,2},{12,3},{0,1},{16,10}}, k = 2;
        System.out.println(rootCount0307(edges, guesses, k));
    }

    static int cnt = 0;
    static int ans = 0;
    public static int rootCount0307(int[][] edges, int[][] guesses, int k) {
        int N = edges.length, n = N + 1;
        List<Integer>[] edgelist = new List[n];
        for (int []cur : edges) {
            int p = cur[0], q = cur[1];
            edgelist[p] = edgelist[p] == null ? new ArrayList<>() : edgelist[p];
            edgelist[q] = edgelist[q] == null ? new ArrayList<>() : edgelist[q];
            edgelist[p].add(q);
            edgelist[q].add(p);
        }
        Set<Long> set = new HashSet<>();
        for (int []cur : guesses) {
            long p = (long) cur[0], q = (long) cur[1];
            set.add(p << 32 | q);
        }
        dfs(0, -1, edgelist, set);
        redfs(0, -1, cnt, edgelist, set, k);
        return ans;
    }

    public static void dfs(int h, int parent, List<Integer>[] edgelist, Set<Long> set) {
        List<Integer> list = edgelist[h];
        if (list != null) {
            for (int n : list) {
                if (n != parent) {
                    if (set.contains((long) h << 32 | n)) {
                        cnt++;
                    }
                    dfs(n, h, edgelist, set);
                }
            }
        }
    }

    public static void redfs(int h, int parent, int cnth, List<Integer>[] edgelist, Set<Long> set, int k) {
        List<Integer> list = edgelist[h];
        if (list != null) {
            for (int n : list) {
                if (n != parent) {
                    if (set.contains((long) h << 32 | n)) cnth--;
                    if (set.contains((long) n << 32 | h)) cnth++;
                    if (cnth >= k) {
                        ans++;
                    }
                    redfs(n, h, cnth, edgelist, set, k);
                }
            }
        }
    }

    public static int rootCount2(int[][] edges, int[][] guesses, int k) {
        Arrays.sort(edges,new Comparator<int[]>(){
            @Override
            public int compare(int[] a,int[] b){
                if(a[0]==b[0]){
                    return a[1]-b[1];
                }else{
                    return a[0]-b[0];
                }
            }
        });
        Arrays.sort(guesses,new Comparator<int[]>(){
            @Override
            public int compare(int[] a,int[] b){
                if(a[0]==b[0]){
                    return a[1]-b[1];
                }else{
                    return a[0]-b[0];
                }
            }
        });
        int N = edges.length;
        int n = N + 1;
        Stack<MultiTreeNode> stack = new Stack<>();
        int rootcount = 0;
        // 构建树
        MultiTreeNode head = new MultiTreeNode(0, new ArrayList<>());
        MultiTreeNode tmpHead = head;
        stack.add(head);
        Set<Integer> set = new HashSet<>();
        while (!stack.isEmpty()) {
            MultiTreeNode cur = stack.pop();
            MultiTreeNode cTree = null;
            for (int j = 0; j < N; j++) {
                if (!set.contains(j)) {
                    int p = edges[j][0], c = edges[j][1];
                    if ((p == cur.val || c == cur.val)) {
                        cTree = new MultiTreeNode(p == cur.val ? c : p, new ArrayList<>());
                        stack.add(cTree);
                        cur.children.add(cTree);
                        set.add(j);
                    }
                }
            }
        }
        // 验证是否 >= k 次
        Map<Integer, Set<Integer>> map = new HashMap<>(); //记录每个头，匹配guests的次数
        stack.add(tmpHead);
        int ans = 0;
        while (!stack.isEmpty()) {
            MultiTreeNode cur = stack.pop();

        }

        while (!stack.isEmpty()) {
            MultiTreeNode cur = stack.pop();
            List<MultiTreeNode> children = cur.children;
            for (int j = 0; j < guesses.length; j++) {
                for (MultiTreeNode node : children) {
                    if ((cur.val == guesses[j][0] && node.val == guesses[j][1] &&
                            (map.get(cur.val) == null || (map.get(cur.val) != null && !map.get(cur.val).contains(node.val))))
                            ||
                            (node.val == guesses[j][0] && cur.val == guesses[j][1] &&
                                    (map.get(node.val) == null || map.get(node.val) != null && !map.get(node.val).contains(cur.val)))) {
                        map.putIfAbsent(guesses[j][0], new HashSet<>());
                        map.get(guesses[j][0]).add(guesses[j][1]);
                        map.putIfAbsent(guesses[j][1], new HashSet<>());
                        map.get(guesses[j][1]).add(guesses[j][0]);
                        stack.add(node);
                        break;
                    }
                }
            }
        }

        return rootcount;
    }


    public static int rootCount(int[][] edges, int[][] guesses, int k) {
        Arrays.sort(edges,new Comparator<int[]>(){
            @Override
            public int compare(int[] a,int[] b){
                if(a[0]==b[0]){
                    return a[1]-b[1];
                }else{
                    return a[0]-b[0];
                }
            }
        });
        Arrays.sort(guesses,new Comparator<int[]>(){
            @Override
            public int compare(int[] a,int[] b){
                if(a[0]==b[0]){
                    return a[1]-b[1];
                }else{
                    return a[0]-b[0];
                }
            }
        });
        int N = edges.length;
        int n = N + 1;
        Stack<MultiTreeNode> stack = new Stack<>();
        int rootcount = 0;
        outer:
        for (int i = 0; i < n; i++) {
            // 以各个节点分别作为头结点，来构建树
            MultiTreeNode head = new MultiTreeNode(i, new ArrayList<>());
            MultiTreeNode tmpHead = head;
            stack.add(head);
            Set<Integer> set = new HashSet<>();
            while (!stack.isEmpty()) {
                MultiTreeNode cur = stack.pop();
                MultiTreeNode cTree = null;
                for (int j = 0; j < N; j++) {
                    int p = edges[j][0], c = edges[j][1];
                    if ((p == cur.val || c == cur.val) && !set.contains(j)) {
                        if (p == cur.val) {
                            cTree = new MultiTreeNode(c, new ArrayList<>());
                        } else if (c == cur.val) {
                            cTree = new MultiTreeNode(p, new ArrayList<>());
                        }
                        stack.add(cTree);
                        cur.children.add(cTree);
                        set.add(j);
                    }
                }
            }

            // 验证是否 >= k 次
            int ans = 0;
            stack.add(tmpHead);
            while (!stack.isEmpty()) {
                MultiTreeNode cur = stack.pop();
                List<MultiTreeNode> children = cur.children;
                for (MultiTreeNode node : children) {
                    for (int j = 0; j < guesses.length; j++) {
                        int guessP = guesses[j][0], guessC = guesses[j][1];
                        if (cur.val == guessP && node.val == guessC) {
                            ans++;
                            if (ans >= k) {
                                rootcount++;
                                continue outer;
                            } else {
                                break;
                            }
                        }
                    }
                    stack.add(node);
                }
            }
        }
        return rootcount;
    }

}
