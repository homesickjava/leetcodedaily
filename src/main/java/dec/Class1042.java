package dec;

import java.util.HashSet;

public class Class1042 {

    public static void main(String[] args) {
        Class1042 obj = new Class1042();
        int[][] paths = new int[][]{{4,1},{4,2},{4,3},{2,5},{1,2},{1,5}};
        int []ans = obj.gardenNoAdj(5, paths);
        for (int k : ans)
            System.out.println(k);
    }

    public int[] gardenNoAdj(int n, int[][] paths) {
        UnionFind1042 uf = new UnionFind1042(n);
        for (int i = 0; i < paths.length; i++) {
            uf.union(paths[i][0], paths[i][1]);
        }
        int maxSize = 0;
        for (int i = 0; i < n; i++) {
            maxSize = Math.max(maxSize, uf.size[i]);
        }
        int ans[] = new int[n];
        for (int i = 1; i <= n; i++) {
            ans[i - 1] = i % maxSize == 0 ? maxSize : i % maxSize;
        }
        return ans;
    }

    class UnionFind1042 {
        int[] size;
        int[] parent;
        int[] help;
        public UnionFind1042(int n) {
            size = new int[n + 1];
            parent = new int[n + 1];
            help = new int[n + 1];
            for (int i = 0; i < n; i++) {
                size[i] = 1;
                parent[i] = i;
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


        public void union(int i1, int i2) {
            int f1 = find(i1);
            int f2 = find(i2);
            if (f1 != f2) {
                if (size[f1] >= size[f2]) {
                    size[f1] += size[f2];
                    parent[f2] = f1;
                } else {
                    size[f2] += size[f1];
                    parent[f1] = f2;
                }
            }
        }
    }
}
