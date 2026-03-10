package jisuanzhihun;

import java.util.*;

public class Class310 {

    public static void main(String[] args) {
        int n = 6;
        int edges[][] = new int[][]{{3,0},{3,1},{3,2},{3,4},{5,4}};
        List<Integer> ans = findMinHeightTrees(n, edges);
        for (int k : ans)
            System.out.println(k);
    }

    static List<Integer> p[] = null;
    static int maxH = 0;
    static List<Integer> ans = new ArrayList<>();
    static boolean visit[] = null;
    public static List<Integer> findMinHeightTrees(int n, int[][] edges) {
        if (n == 1) {
            ans.add(0);
            return ans;
        }
        p = new List[n];
        for (int i = 0; i < n; i++) {
            p[i] = new ArrayList<>();
        }
        for (int[] cur : edges) {
            p[cur[0]].add(cur[1]);
            p[cur[1]].add(cur[0]);
        }
        visit = new boolean[n];
        int[] parent = new int[n];
        Arrays.fill(parent, -1);
        //找到与0节点最远的节点x
        visit[0] = true;
        findLongestPath(0, -1, 0, parent);
        int x = start;
        //找到与x节点最远的节点y
        maxH = 0;
        Arrays.fill(visit, false);
        visit[start] = true;
        Arrays.fill(parent, -1);
        findLongestPath(start, -1, 0, parent);
        int y = start;
        //找出x到y之间的路径
        List<Integer> routh = new ArrayList<>();
        while (y != -1) {
            routh.add(y);
            y = parent[y];
        }
        if (routh.size() % 2 == 0) {
            ans.add(routh.get(routh.size() / 2 - 1));
        }
        ans.add(routh.get(routh.size() / 2));
        return ans;
    }

    static  int start = -1;
    public static void findLongestPath(int a, int head, int h, int[] parent) {
        if (p[a].size() == 1 && !visit[a]) {
            if (h > maxH) {
                start = a;
                maxH = h;
            }
            return;
        }
        List<Integer> list = p[a];
        for (int c : list) {
            if (c != head) {
                parent[c] = a;
                findLongestPath(c, a, h + 1, parent);
            }
        }
    }
}
