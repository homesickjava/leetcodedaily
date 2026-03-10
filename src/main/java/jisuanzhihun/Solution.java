package jisuanzhihun;

import java.util.LinkedList;
import java.util.Queue;

class Solution {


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



    static int [][]dir = new int[][]{{-1, 1}, {0, 1}, {1, 1}};

    public static int maxMoves(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int [][]dp = new int[n][m];
        Queue<int[]> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            queue.add(new int[]{i, 0});
        }
        int max = 0;
        boolean [][]visit = new boolean[n][m];
        while (!queue.isEmpty()) {
            int cur[] = queue.poll();
            visit[cur[0]][cur[1]] = true;
            for (int k = 0; k < dir.length; k++) {
                int x = cur[0] + dir[k][0];
                int y = cur[1] + dir[k][1];
                if (x >= 0 && x < n && y >= 0 && y < m && !visit[x][y] && grid[x][y] > grid[cur[0]][cur[1]]) {
                    dp[x][y] = Math.max(dp[x][y], dp[cur[0]][cur[1]] + 1);
                    queue.add(new int[]{x, y});
                    max = Math.max(max, dp[x][y]);
                }
            }
        }
        return max;
    }




}
