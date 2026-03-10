package lc202403;

import common.MultiTreeNode;

import java.util.*;

public class Class1976 {

    public static void main(String[] args) {
        int n = 7, roads[][] = {{0,6,7},{0,1,2},{1,2,3},{1,3,3},{6,3,3},{3,5,1},{6,5,1},{2,5,1},{0,4,5},{4,6,2}};
        System.out.println(countPaths(n, roads));
    }

    public static int countPaths(int n, int[][] roads) {
        int N = roads.length;
        int mod = 10^9 + 7;
        int [][]min = new int[N][N];
        Stack<Integer> stack = new Stack<>();
        stack.add(0);
        boolean [][] f = new boolean[n][n];
        for (int i = 0; i < N; i++) {
            Arrays.fill(min[i], Integer.MAX_VALUE);
        }
        int ans = 0;
        while (!stack.isEmpty()) {
            int h = stack.pop();
            for (int i = 0; i < N; i++) {
                int cur[] = roads[i];
                if (!f[cur[0]][cur[1]] && !f[cur[1]][cur[0]] && (cur[0] == h || cur[1] == h)) {
                    int next = cur[0] == h ? cur[1] : cur[0];
                    int dist = h == 0 ?
                            Math.min(cur[2], min[cur[0]][cur[1]]) :
                            cur[2] + Math.min(min[0][h], min[h][0]);
                    if (next == n - 1 ) {
                        ans = dist < min[0][next] ? 1 : ans+1;
                    }
                    min[0][next] = Math.min(min[0][next], dist);
                    min[next][0] = Math.min(min[next][0], dist);
                    if (h != 0) {
                        dist = Math.min(cur[2], Math.min(min[cur[0]][cur[1]], min[cur[1]][cur[0]]));
                    }
                    min[cur[0]][cur[1]] = dist;
                    min[cur[1]][cur[0]] = dist;
                    stack.add(next);
                    f[cur[0]][cur[1]] = true;
                    f[cur[1]][cur[0]] = true;

                }
            }
        }
        return ans % mod;
    }
}
