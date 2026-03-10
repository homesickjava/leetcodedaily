package july.daily;

public class Class741 {

    public static void main(String[] args) {
        Class741 obj = new Class741();
        int[][] grid = new int[][]{{0, 1, -1},
                {1, 0, -1},
                {1, 1,  1}};
        System.out.println(obj.cherryPickup(grid));
    }

    public int cherryPickup2(int[][] grid) {
        int N = grid.length;
        int ans = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == 1)
                    ans++;
            }
        }
        if (grid[0][0] == -1 || grid[N-1][N-1] == -1)
            return 0;
        return ans;
    }

    public int cherryPickup(int[][] grid) {
        int N = grid.length;
        if (grid[0][0] == -1 || grid[N-1][N-1] == -1)
            return 0;
        int[][] dp = new int[N][N];
        return process(0, 0, grid, dp, 0, false);
    }

    public int process(int row, int col, int[][]grid, int[][]dp, int ans, boolean back) {
        if (back && row == 0 && col == 0) {
            return ans;
        }
        if (row == grid.length - 1 && col == grid.length - 1) {
            back = true;
        }
        if (grid[row][col] == -1)
            return Integer.MIN_VALUE;
        if (grid[row][col] == 1) {
            grid[row][col] = 0;
            ++ans;
            dp[row][col]++;
        }
        if (!back) {
            int ans1 = (row + 1 < grid.length) ? process(++row, col, grid, dp, ans, back) : ans;
            int ans2 = (col + 1 < grid.length) ? process(row, ++col, grid, dp, ans, back) : ans;
            ans = Math.max(ans1, ans2);
            dp[row][col] = Math.max(process(++row, col, grid, dp, ans, back), process(row, ++col, grid, dp, ans, back));
        } else {
            int ans1 = (col >= 1) ? process(row, --col, grid, dp, ans, back) : ans;
            int ans2 = (row >= 1) ? process(--row, col, grid, dp, ans, back) : ans;
            ans = Math.max(ans1, ans2);
        }
        return ans;
    }


}
