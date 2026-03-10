package august.daily;

public class ClassRace201 {

    public static void main(String[] args) {
        int[][] grid = new int[][]{{9,9,8,1},{5,6,2,6},{8,2,6,4},{6,2,2,2}};
        int [][]ans = largestLocal(grid);
        for (int i = 0; i < ans.length; i++) {
            for (int j = 0; j < ans[0].length; j++) {
                System.out.println(ans[i][j]);
            }
        }
    }

    public static int[][] largestLocal(int[][] grid) {
        int n = grid.length;
        int [][]ans = new int[n - 2][n - 2];
        int max = 0;
        int kcol = 0;
        int krow = 0;
        for (int k = 0; k < n - 2; k++) {
            kcol = k;
            for (int m = 0; m < n - 2; m++) {
                int R = k + 3;
                for (int i = k; i < R; i++) {
                    for (int j = k; j < R; j++) {
                        max = Math.max(max, grid[i][j]);
                    }
                }
                ans[k][kcol] = max;
                ++kcol;
            }
        }
        return ans;
    }

}
