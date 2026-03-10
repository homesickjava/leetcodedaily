package j202310.hwod;

import java.util.LinkedList;
import java.util.Queue;

public class Cantin {

    static int [][]dir = new int[][]{{0,1},{0,-1},{1,0},{-1,0}};
    static int [][]arr = new int[][]{{2,1,2,3},{1,0,1,0},{1,1,0,0},{0,1,0,0}};
    static int ans = 0;

    public static void main(String[] args) {
        System.out.println(process(arr));
    }

    public static int process(int[][] arr) {
        int n = arr.length, m = arr[0].length;
        Queue<int[]> queue = new LinkedList<>();
        outer:
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (arr[i][j] == 2) {
                    queue.add(new int[]{i, j});
                    arr[i][j] = -1;
                    break outer;
                }
            }
        }

        boolean isValid = false;
        while (!queue.isEmpty()) {
            int[] start = queue.poll();
            int a = start[0], b = start[1];
            for (int i = 0; i < dir.length; i++) {
                int x = a + dir[i][0];
                int y = b + dir[i][1];
                if (x >= 0 && x < m && y >= 0 && y < n) {
                    if (arr[x][y] == 1 || arr[x][y] == -1) continue;
                    else if (arr[x][y] == 0) {
                        queue.add(new int[]{x, y});
                        arr[x][y] = -1;
                    }
                    else if (arr[x][y] == 3) {
                        ans++;
                        queue.add(new int[]{x, y});
                        arr[x][y] = -1;
                    }
                    else if (arr[x][y] == 2) {
                        isValid = true;
                        queue.add(new int[]{x, y});
                        arr[x][y] = -1;
                    }
                }
            }
        }
        if (isValid) return ans;
        else return 0;
    }
}
