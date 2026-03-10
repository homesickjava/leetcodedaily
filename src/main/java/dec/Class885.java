package dec;

public class Class885 {

    public static void main(String[] args) {
        int [][]ans = spiralMatrixIII(5, 6, 1, 4);
        for (int []arr : ans) {
            System.out.print("["+arr[0] + "," + arr[1]+"]");
        }
        System.out.println();
    }

    public static int[][] spiralMatrixIII(int rows, int cols, int rStart, int cStart) {
        int [][]ans = new int[rows * cols][2];
        int right = cStart + 1, down = rStart + 1, left = cStart - 1, up = rStart;
        int i = rStart, j = cStart;
        ans[0] = new int[]{rStart, cStart};
        int idx = 1;
        while (i < rows && j < cols) {
            if (up >= 0) {
                while (j < Math.min(right, cols - 1))
                    ans[idx++] = new int[]{i, ++j};
            } else {
                j = Math.min(right, cols - 1);
                i--;
            }
            if (up < 0 && right >= cols && down >= rows && left < 0) break;
            up--;
            if (right < cols) {
                while (i < Math.min(down, rows - 1))
                    ans[idx++] = new int[]{++i, j};
            } else {
                i = Math.min(down, rows - 1);
                j++;
            }
            if (up < 0 && right >= cols && down >= rows && left < 0) break;
            right++;
            if (down < rows) {
                while (j > Math.max(left, 0))
                    ans[idx++] = new int[]{i, --j};
            } else {
                j = Math.max(left, 0);
                i++;
            }
            if (up < 0 && right >= cols && down >= rows && left < 0) break;
            down++;
            if (left >= 0) {
                while (i > Math.max(up, 0))
                    ans[idx++] = new int[]{--i, j};
            } else {
                i = Math.max(up, 0);
                j--;
            }
            if (up < 0 && right >= cols && down >= rows && left < 0) break;
            left--;
        }
        return ans;
    }


}
