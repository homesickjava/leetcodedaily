package jisuanzhihun;

import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Stack;

public class Class2617 {

    public static void main(String[] args) {
        int [][]grid = {{0,1,0}};
        System.out.println(minimumVisitedCells(grid));
    }

    public static int minimumVisitedCells(int[][] grid) {
        int N = grid.length, M = grid[0].length;
        int [][]dp = new int[N][M];
        for (int i = 0; i < N; i++) {
            Arrays.fill(dp[i], Integer.MAX_VALUE);
        }
        dp[0][0] = 1;

        return dp[N - 1][M - 1] == Integer.MAX_VALUE ? -1 : dp[N - 1][M - 1];
    }


}
