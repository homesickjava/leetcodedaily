package lc202404;

import java.util.*;

class TreeAncestor {

    public static void main(String[] args) {
        int n = 7;
        int[] parent = new int[]{-1,0,0,1,1,2,2};
        TreeAncestor ta = new TreeAncestor(n, parent);
        System.out.println(ta.getKthAncestor(3,1));
        System.out.println(ta.getKthAncestor(5,2));
        System.out.println(ta.getKthAncestor(6,3));
    }

    public TreeAncestor(int n, int[] parent) {
        List[] p = new List[n];
        int k = 0;
        while (Math.pow(2, k) < n) {
            ++k;
        }
        int[][] dp = new int[n][k];
        for (int i = 0; i < n; i++) {
            p[i] = new ArrayList();
        }
        for (int i = 0; i < parent.length; i++) {
            p[i].add(parent[i]);
            int m = i;
            dp[m][0] = parent[i];
        }

    }

    public int getKthAncestor(int node, int k) {
        return 0;
    }

    /*
    public int getKthAncestor2(int node, int k) {
        if (k >= n) return -1;
        if (k == 0) return dp[node][k];
        if (dp[node][k] != 0) return dp[node][k];
        return dfs(node, node, k , 0);
    }

    public int dfs(int node, int pointer, int k, int h) {
        if (h == k) {
            dp[node][k] = pointer;
            return dp[node][k];
        }
        if (h >= n) return -1;
        if (parent[pointer] != -1) {
            dp[node][h + 1] = parent[pointer];
            return dfs(node, parent[pointer], k, h + 1);
        }
        return -1;
    }

     */
}
