package lc202403;


import common.MultiTreeNode;

import java.util.*;

public class Class2368 {

    public static void main(String[] args) {
        int n = 7, edges[][] = {{0,1},{0,2},{0,5},{0,4},{3,2},{6,5}}, restricted[] = {4,2,1};
        System.out.println(reachableNodes4(n, edges, restricted));
    }


    public static int reachableNodes4(int n, int[][] edges, int[] restricted) {
        int N = edges.length, M = restricted.length;
        List<Integer> p[] = new List[n];
        for (int i = 0; i < n; i++) {
            p[i] = new ArrayList<>();
        }
        for (int i = 0; i < N; i++) {
            p[edges[i][0]].add(edges[i][1]);
            p[edges[i][1]].add(edges[i][0]);
        }
        boolean restrict[] = new boolean[n];
        for (int i = 0; i < M; i++) {
            restrict[restricted[i]] = true;
        }
        HashSet<Integer> set = new HashSet<>();
        set.add(0);
        return bfs(p, restrict, 0, set);
    }

    static  int ans = 1;
    public static int bfs(List<Integer> p[], boolean restrict[], int h, HashSet<Integer> set) {
        List<Integer> child = p[h];
        boolean b1 = child.removeAll(set);
        for (int k : child) {
            if (!restrict[k]) {
                set.add(k);
                ans++;
                bfs(p, restrict, k, set);
            }
        }
        return ans;
    }

    public static int reachableNodes3(int n, int[][] edges, int[] restricted) {
        int N = edges.length, M = restricted.length;
        int ans = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] == b[1] ? a[0] - b[0] : a[1] - b[1]);
        for (int i = 0; i < N; i++) {
            pq.add(edges[i]);
        }
        int p[] = new int[n];
        int sets[] = new int[n];
        int num[] = new int[n];
        boolean f[] = new boolean[n];
        for (int i = 0; i < n; i++) {
            num[i] = i;
            sets[i] = 1;
        }
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            sets[cur[0]] += sets[cur[1]];
            p[cur[1]] = p[cur[0]];
        }
        return ans;
    }

    public static int reachableNodes2(int n, int[][] edges, int[] restricted) {
        int N = edges.length, M = restricted.length;
        List<Integer> rest = new ArrayList<>();
        for (int i = 0; i < M; i++) {
            rest.add(restricted[i]);
        }
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int i = 0; i < N; i++) {
            int p = edges[i][0], q = edges[i][1];
            map.putIfAbsent(p, new ArrayList<>());
            map.putIfAbsent(q, new ArrayList<>());
            map.get(p).add(q);
            map.get(q).add(p);
        }
        MultiTreeNode tree = new MultiTreeNode(0, new ArrayList<>());
        Stack<MultiTreeNode> stack = new Stack<>();
        stack.add(tree);
        int ans = 1;
        Set<Integer> set = new HashSet<>();
        set.add(0);
        while (!stack.isEmpty()) {
            MultiTreeNode cur = stack.pop();
            List<Integer> child = map.get(cur.val);
            for (int c : child) {
                if (!rest.contains(c) && !set.contains(c)) {
                    MultiTreeNode childnode = new MultiTreeNode(c, new ArrayList<>());
                    cur.children.add(childnode);
                    stack.add(childnode);
                    set.add(c);
                    ans++;
                }
            }
        }
        return ans;
    }

    public static int reachableNodes(int n, int[][] edges, int[] restricted) {
        int N = edges.length, M = restricted.length;
        List<Integer> rest = new ArrayList<>();
        for (int i = 0; i < M; i++) {
            rest.add(restricted[i]);
        }
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int i = 0; i < N; i++) {
            int p = edges[i][0], q = edges[i][1];
            map.putIfAbsent(p, new ArrayList<>());
            map.putIfAbsent(q, new ArrayList<>());
            map.get(p).add(q);
            map.get(q).add(p);
        }
        Stack<Integer> stack = new Stack<>();
        stack.add(0);
        int ans = 1;
        Set<Integer> set = new HashSet<>();
        set.add(0);
        while (!stack.isEmpty()) {
            int cur = stack.pop();
            List<Integer> child = map.get(cur);
            for (int i = 0; i < child.size(); i++) {
                int c = child.get(i);
                if (!rest.contains(c) && !set.contains(c)) {
                    stack.add(c);
                    ans++;
                    set.add(c);
                }
            }
        }
        return ans;
    }

}
