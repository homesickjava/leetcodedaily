package lc2025.lc202507;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class DW0719 {

    public static void main(String[] args) {
        int nums[] = new int[]{-1,5,7,0};
        System.out.println(splitArray(nums));
    }

    public static int countIslands(int[][] grid, int k) {
        int M = grid.length;
        int N = grid[0].length;
        boolean[][] visited = new boolean[M][N];
        dp(0, 0, grid, k, visited);
        return res;
    }

    static int res = 0;
    static int sum= 0;

    public static void dp(int i, int j, int grid[][], int k, boolean[][] visited) {
        int M = grid.length;
        int N = grid[0].length;
        if(i < M && j < N && !visited[i][j]) {
            visited[i][j] = true;
            if(grid[i][j] != 0) {
                sum += grid[i][j];
                if(j+1<N && grid[i][j+1] != 0) {
                    dp(i, j+1, grid, k, visited);
                }
                if(i+1<M && grid[i+1][j] != 0) {
                    dp(i+1, j, grid, k, visited);
                }
            } else {
                if (sum % k == 0) res++;
                dp(i+1, j, grid, k, visited);
                dp(i, j+1, grid, k, visited);
            }
        }
    }

    public static long splitArray(int[] nums) {
        int N = nums.length;
        Set<Integer> idxset = new HashSet<>();
        long sum1 = 0l, sum2 = 0l;
        if (N == 0) return 0;
        if (N >= 2) sum2 += nums[0] + nums[1];
        else if (N == 1) sum2 += nums[0];
        for (int i = 2; i < N; i++) {
            boolean f = false;
            int k = N/2;
            for (int j = i + 1; j <= i * i; j++) {

            }
            if (!f) {
                sum1 += nums[i];
                idxset.add(i);
            }
        }
        return Math.abs(sum2 - sum1);
    }

}
