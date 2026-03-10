package oct;

public class Class741 {

    public static void main(String[] args) {
        Class741 obj = new Class741();
        int [][]grid = new int[][]{{1,1,1,1,0,0,0},{0,0,0,1,0,0,0},{0,0,0,1,0,0,1},{1,0,0,1,0,0,0},{0,0,0,1,0,0,0},{0,0,0,1,0,0,0},{0,0,0,1,1,1,1}};
        System.out.println(obj.cherryPickup(grid));
    }

    public int cherryPickup(int[][] grid) {
        if (grid.length == 1) {
            return grid[0][0] == -1 ? 0 :
                    grid[0][0] == 0 ? 0 :
                            1;
        }
        int res = process(grid, 0, 0);
        if (direct == 'g') {
            return 0;
        } else {
            return ans;
        }
    }

    /**
     * i, j 起始点位置
     * x, y 当前位置
     * 返回：起始点位置到当前位置所获得的最大的樱桃数
     */
    public int progress2(int[][]grid, int i, int j, int x, int y) {
        if (i == 0 && j == 0) {

        }
        return 0;
    }


    int ans = 0;
    char direct = 'g';
    public int process(int[][]grid, int i, int j) {
        if (grid[i][j] == 1) {
            grid[i][j] = 0;
            ans += 1;
        }
        if (i == grid.length - 1 && j == grid[0].length - 1 && direct == 'g') {
            direct = 'b';
            return ans;
        }
        if (i == 0 && j == 0 && direct == 'b') {
            return ans;
        }
        if (direct == 'g') {
            if (i+1 < grid.length && j < grid[0].length && grid[i+1][j] != -1)
                ans = Math.max(ans, process(grid, i + 1, j));
            if (i < grid.length && j+1 < grid[0].length && grid[i][j+1] != -1)
                ans = Math.max(ans, process(grid, i, j + 1));
        }
        if (direct == 'b') {
            if ((i >= 1 && i < grid.length+1) && j < grid[0].length && grid[i-1][j] != -1)
                ans = Math.max(ans, process(grid, i - 1, j));
            if (i < grid.length && (j < grid[0].length + 1 && j >= 1) && grid[i][j-1] != -1)
                ans = Math.max(ans, process(grid, i, j - 1));
        }
        return ans;
    }

}
