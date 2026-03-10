package dec.zuoshen.c202212MonW2;

public class Class827 {

    public static void main(String[] args) {
        Class827 obj = new Class827();
        int [][]grid = new int[][]{{1, 1}, {1, 1}};
        System.out.println(obj.largestIsland(grid));
    }

    public int largestIsland(int[][] grid) {
        int ans = 0;
        int islandId = 2;
        int n = grid.length;
        int m = grid[0].length;
        int [][]direct = new int[][]{{0,1}, {0, -1}, {1, 0}, {-1, 0}};
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 1) {
                    infect(grid, i, j, islandId++, n, m, direct);
                }
            }
        }
        int size[] = new int[islandId];
        boolean visited[] = new boolean[islandId];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] != 0) {
                    ans = Math.max(ans, ++size[grid[i][j]]);
                }
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 0) {
                    int up = i - 1 >= 0 ? grid[i - 1][j] : 0;
                    int down = i + 1 < n ? grid[i + 1][j] : 0;
                    int left = j - 1 >= 0? grid[i][j - 1] : 0;
                    int right = j + 1 < m ? grid[i][j + 1] : 0;
                    int merge = 1 + size[up];
                    visited[up] = true;
                    if (!visited[down]) {
                        merge += size[down];
                        visited[down] = true;
                    }
                    if (!visited[left]) {
                        merge += size[left];
                        visited[left] = true;
                    }
                    if (!visited[right]) {
                        merge += size[right];
                        visited[right] = true;
                    }
                    ans = Math.max(ans, merge);
                    visited[up] = false;
                    visited[down] = false;
                    visited[left] = false;
                    visited[right] = false;
                }
            }
        }
        return ans;
    }

    public void infect(int[][] grid, int i, int j, int v, int n, int m, int direct[][]) {
        if (i < 0 || i == n || j < 0 || j == m || grid[i][j] != 1) return;
        if (grid[i][j] == 1)
            grid[i][j] = v;
        for (int k = 0; k < direct.length; k++) {
            infect(grid, i + direct[k][0], j + direct[k][1], v, n, m, direct);
        }
    }

}
