package dec;

public class Class59 {

    public static void main(String[] args) {
        int[][] ans = generateMatrix(4);
        for (int i = 0; i < ans.length; i++) {
            for (int j = 0; j < ans[0].length; j++) {
                System.out.print(ans[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static int[][] generateMatrix(int n) {
        int up = 0, right = n - 1, down = n - 1, left = 0;
        int i = 0, j = -1;
        int res[][] = new int[n][n];
        int k = 1;
        while (up < n && right >= 0 && down >= 0 && left < n) {
            for (j = j + 1; j <= right; j++) {      // i = 0, j = col - 1
                res[i][j] = k++;
            }
            j--;
            if (up == down) break;
            up++;
            for (i = i + 1; i <= down; i++) {  // i = row - 1, j = col - 1
                res[i][j] = k++;
            }
            i--;
            if (left == right) break;
            right--;
            for (j = j - 1; j >= left; j--) {
                res[i][j] = k++;
            }
            j++;
            if (up == down) break;
            down--;
            for (i = i - 1; i >= up; i--) {
                res[i][j] = k++;
            }
            i++;
            if (left == right) break;
            left++;
        }
        return res;
    }

}
