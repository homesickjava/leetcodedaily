package j202310.hwod;

import java.util.Scanner;

public class GoToCantin {

    public static void main(String[] args) {
//        Scanner scn = new Scanner(System.in);
//        int m = scn.nextInt();
//        int n = scn.nextInt();
        System.out.println(getNumOfCantin(arr));
    }

    static int [][]dir = new int[][]{{0,1},{0,-1},{1,0},{-1,0}};
    static int [][]arr = new int[][]{{2,1,0,3},{0,1,2,1},{0,3,0,0},{0,0,0,0}};
    static int ans = 0;

    public static int getNumOfCantin(int[][] arr) {
        int m = arr.length;
        int n = arr[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (arr[i][j] == -1 || arr[i][j] == 1) continue;
                if (arr[i][j] == 2) {
                    dfs(i, j, m, n);
                }
            }
        }
        return ans;
    }

    public static void dfs(int k, int l, int m, int n) {
        for (int i = 0; i < dir.length; i++) {
            int x = k + dir[i][0];
            int y = l + dir[i][1];
            if (x >= 0 && x < m && y >= 0 && y < n) {
                if (arr[x][y] == 0) {
                    arr[x][y] = -1;
                    dfs(x, y, m, n);
                }
                if (arr[x][y] == 1) continue;
                if (arr[x][y] == 3) arr[x][y] = (2) ^ k ^ l;
                else if ((arr[x][y] ^ k ^ l) != 2) {
                    ans++;
                    continue;
                }
            }
        }
    }

}
