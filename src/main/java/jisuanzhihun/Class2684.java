package jisuanzhihun;

public class Class2684 {

    public static void main(String[] args) {
        int [][]grid = {
                {270,192,213,26, 270},
                {288,99, 1,  136,98},
                {143,168,117,127,38},
                {193,218,16, 61, 216},
                {59, 224,106,9,  144},
                {253,166,202,132,281},
                {233,197,253,98, 36},
                {105,289,255,277,98},
                {247,125,15, 275,35},
                {208,76, 147,22, 124},
                {198,245,6,  167,105},
                {28, 100,15, 84, 300},
                {197,263,2,  251,155},
                {87, 41, 216,91, 112},
                {263,32, 225,102,298}};
        System.out.println(maxMoves(grid));
    }

    static int max = 0;
    public static int maxMoves(int[][] grid) {
        int N = grid.length, M = grid[0].length;
        int[][] dp = new int[N][M];
        boolean [][]visit = new boolean[N][M];
        for (int i = 0; i < N; i++) {
            dfs(i, 0, grid, dp, visit);
        }
        return max;
    }

    public static void dfs(int i, int j, int[][] grid, int[][] dp, boolean [][]visit) {
        int n = grid.length, m = grid[0].length;
        if (i >= n || j >= m) return;
        int[][] dir = new int[][]{{0, 1}, {-1, 1}, {1, 1}};
        for (int dire[] : dir) {
            int x = i + dire[0];
            int y = j + dire[1];
            if (x >= 0 && x < n && y >= 0 && y < m && !visit[x][y] && grid[x][y] > grid[i][j]) {
                dp[x][y] = Math.max(dp[x][y], 1 + dp[i][j]);
                visit[x][y] = true;
                dfs(x, y, grid, dp, visit);
                max = Math.max(max, dp[x][y]);
            }
        }
    }
}
