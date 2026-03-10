package dec;

import java.util.LinkedList;
import java.util.Queue;

public class Class827 {

    public static void main(String[] args) {
        Class827 obj = new Class827();
        int[][] grid = new int[][]{{1, 1}, {1, 1}};
        System.out.println(obj.largestIsland(grid));
    }

    public int largestIsland(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        Queue<int[]> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 0) {
                    queue.add(new int[]{i, j});
                }
            }
        }
        if (queue.isEmpty()) return n * m;
        int max = 0;
        while (!queue.isEmpty()) {
            UnionFind827 uf = new UnionFind827(n * m);
            int p[] = queue.poll();
            grid[p[0]][p[1]] = 1;
            for (int k = 0; k < n; k++) {
                for (int q = 0; q < m; q++) {
                    if (grid[k][q] == 1) {
                        if (q + 1 < m && grid[k][q + 1] == 1)
                            uf.union(k * m + q, k * m + (q + 1));
                        if (q - 1 >= 0 && grid[k][q - 1] == 1)
                            uf.union(k * m + q, k * m + (q - 1));
                        if (k + 1 < n && grid[k + 1][q] == 1)
                            uf.union(k * m + q, (k + 1) * m + q);
                        if (k - 1 >= 0 && grid[k - 1][q] == 1)
                            uf.union(k * m + q, (k - 1) * m + q);
                    }
                }
            }
            for (int k = 0; k < uf.size.length; k++) {
                max = Math.max(max, uf.size[uf.parent[k]]);
            }
            grid[p[0]][p[1]] = 0;
        }
        return max;
    }

    class UnionFind827 {
        private int []parent;
        private int []size;
        private int []help;

        public UnionFind827(int N) {
            parent = new int[N];
            size = new int[N];
            help = new int[N];
            for (int i = 0; i < N; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        private int find(int i) {
            int hi = 0;
            while (i != parent[i]) {
                help[hi++] = i;
                i = parent[i];
            }
            for (hi--; hi >= 0; hi--) {
                parent[help[hi]] = i;
            }
            return i;
        }

        public void union(int i, int j) {
            int f1 = find(i);
            int f2 = find(j);
            if (f1 != f2) {
                if (size[i] >= size[j]) {
                    parent[f2] = f1;
                    size[f1] = size[f1] + size[f2];
                } else {
                    parent[f1] = f2;
                    size[f2] = size[f1] + size[f2];
                }
            }
        }
    }
}
