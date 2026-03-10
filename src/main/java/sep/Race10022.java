package sep;

public class Race10022 {

    public static void main(String[] args) {
        int [][]grid = new int[][]{{1,2,3},{4,5,6},{7,8,9}};//{{6,2,1,3},{4,2,1,5},{9,2,8,7},{4,1,2,9}};
        System.out.println(maxSum(grid));
    }

    public static int maxSum(int[][] grid) {
        int max = 0;
        for (int i = 1; i + 1 < grid.length; i++) {
            for (int j = 1; j + 1 < grid[0].length; j++) {
                int sum = grid[i-1][j-1] + grid[i-1][j] + grid[i-1][j+1] +
                           grid[i][j] +
                          grid[i+1][j-1] + grid[i+1][j] + grid[i+1][j+1];
                max = Math.max(max, sum);
            }
        }
        return max;
    }


}
