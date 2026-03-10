package jisuanzhihun;

import java.util.*;

public class Class2867 {

    public static void main(String[] args) {
        int n = 6, edges[][] = new int[][]{{1,2},{1,3},{2,4},{3,5},{3,6}};
        System.out.println(countPaths(n, edges));
    }

    static List<Integer>[] p = null;
    static boolean prime[] = null;
    static List<Integer> nodes = null;
    public static long countPaths(int n, int[][] edges) {
        if (n == 1) return 0;
        //寻找n以内的质数
        prime = new boolean[n + 1];
        Arrays.fill(prime, true);
        prime[0] = false; prime[1] = false;
        for (int i = 2; i <= n; i++) {
            if (prime[i]) {
                for (int j = i * i; j * i <= n; j++) {
                    prime[i * j] = false;
                }
            }
        }
        p = new List[n + 1];
        for (int i = 0; i <= n; i++) {
            p[i] = new ArrayList();
        }
        for (int[] arr : edges) {
            p[arr[0]].add(arr[1]);
            p[arr[1]].add(arr[0]);
        }
        int cnt[] = new int[n + 1];
        int last = 0;
        long ans = 0l;
        for (int i = 0; i <= n; i++) {
            if (prime[i]) { //只查找质数节点
                nodes = new ArrayList<>();
                dfs(i, -1);  //查找所有的非质数节点的联通量
                cnt[i] = nodes.size();
                ans += (long) cnt[i] * last;
                last += cnt[i];
            }
        }
        ans += last;
        return ans;
    }

    public static void dfs(int node, int h) {
        List<Integer> child = p[node];
        for (int c : child) {
            if (c != h && !prime[c]) {
                nodes.add(c);
                dfs(c, node);
            }
        }
    }


}
